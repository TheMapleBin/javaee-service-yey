# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Repository layout

This directory is a collection of Java 21 / Spring Boot Maven projects, not a single Maven reactor at the repository root.

- `gateway-service-master/` — standalone Spring Cloud Gateway MVC application. It listens on port `9090` and routes `/v1/user/**`, `/v1/order/**`, `/v1/logistics/**`, `/v1/file/**`, `/v1/site/**`, and `/v1/warehouse/**` to local backend services. The custom `Token` gateway filter validates JWTs and forwards `X-User-Id`, `X-Username`, and `X-Role-Ids` headers.
- `tms-service-master/` — main multi-module TMS backend. Parent modules are `common`, `database`, `user-api`, `user-svc`, `order-svc`, `system-svc`, `file-svc`, and `logistics-svc`.
- `file-service-master/` — separate/legacy multi-module file service with `file-api` and `file-svc`. Its `file-svc` exposes REST file endpoints and a Dubbo `FileClient` implementation registered through Nacos.

There is no Maven wrapper in this repository; use the system `mvn` command.

## Common commands

Run commands from the Maven project root named in the command; the top-level directory has no `pom.xml`.

```bash
# Build/test the main TMS multi-module project
cd tms-service-master && mvn test
cd tms-service-master && mvn package

# Build/test a single TMS module and required upstream modules
cd tms-service-master && mvn -pl user-svc -am test
cd tms-service-master && mvn -pl order-svc -am test
cd tms-service-master && mvn -pl system-svc -am test
cd tms-service-master && mvn -pl file-svc -am test
cd tms-service-master && mvn -pl logistics-svc -am test

# Run one test class in a module
cd tms-service-master && mvn -pl user-svc -am -Dtest=SomeTest test

# Run a TMS Spring Boot service
cd tms-service-master && mvn -pl user-svc -am spring-boot:run
cd tms-service-master && mvn -pl order-svc -am spring-boot:run
cd tms-service-master && mvn -pl system-svc -am spring-boot:run
cd tms-service-master && mvn -pl file-svc -am spring-boot:run
cd tms-service-master && mvn -pl logistics-svc -am spring-boot:run

# Gateway service
cd gateway-service-master && mvn test
cd gateway-service-master && mvn -Dtest=GatewayServiceApplicationTests test
cd gateway-service-master && mvn spring-boot:run

# Separate file-service project. Install TMS shared artifacts first because file-service-master/file-svc depends on com.yey.tms:common and com.yey.tms:database.
cd tms-service-master && mvn install
cd ../file-service-master && mvn test
cd ../file-service-master && mvn -pl file-svc -am spring-boot:run
```

No lint-specific Maven plugin is configured in the POM files that were inspected.

## Runtime configuration

- Backend services use MySQL database `tms`. The schema lives in `tms-service-master/database/src/main/resources/tables.sql`.
- Most `tms-service-master` services read JDBC settings from `TMS_JDBC_URL`, `TMS_JDBC_USERNAME`, and `TMS_JDBC_PASSWORD`, defaulting to `jdbc:mysql://localhost:3306/tms`, `root`, and `root`.
- Nacos config defaults are usually `NACOS_SERVER_ADDR=127.0.0.1:8848`, `NACOS_USERNAME=nacos`, and `NACOS_PASSWORD=nacos1234`. The gateway and the separate `file-service-master` use hard-coded local Nacos settings in their YAML files.
- File services use MinIO. The `tms-service-master/file-svc` defaults are `TMS_MINIO_ENDPOINT=http://localhost:9000`, `TMS_MINIO_ACCESS_KEY=admin`, `TMS_MINIO_SECRET_KEY=minioadmin123`, and `TMS_MINIO_BUCKET=tms`.
- Default service ports in local YAML files:
  - gateway: `9090`
  - `tms-service-master/user-svc`: `8082`
  - `tms-service-master/order-svc`: `8081`
  - `tms-service-master/system-svc`: `8083`
  - `tms-service-master/file-svc`: `8084`
  - `tms-service-master/logistics-svc`: `8083`
  - `file-service-master/file-svc`: `8084`
- Check port configuration before running multiple services together: `system-svc` and `logistics-svc` both default to `8083`, while the gateway route table expects logistics on `8083`, system on `8084`, file on `8085`, user on `8082`, and order on `8081`.

## Architecture notes

### Shared TMS modules

- `common` contains API envelope and cross-service web concerns. Controllers generally return `ApiResponse<T>` (`code`, `message`/`msg`, `data`), and `GlobalExceptionHandler` converts validation, unreadable request body, business, and uncaught exceptions to failure responses.
- `database` contains MyBatis-Flex integration: `BaseModel` defines common fields and logical delete metadata, `CommonFieldSetter` populates create/modify fields through MyBatis-Flex insert/update listeners, and `MyBatisFlexConfig` enables SQL audit logging.
- The `tms-service-master` parent configures Lombok, MyBatis-Flex annotation processing, and MapStruct annotation processing through `maven-compiler-plugin`.

### Service modules

- `user-svc` owns authentication/user/role/driver/staff-facing endpoints. It uses `spring-security-crypto` for password handling and has `RoleProperties` for admin/driver role IDs.
- `order-svc` owns order, order item, material, waybill, and app credential flows. It uses MapStruct converters for order DTO/VO mapping and reads `TMS_APP_SECRET` for app-level credentials.
- `system-svc` owns site and warehouse management plus frontend support endpoints.
- `logistics-svc` owns logistics records and actions such as accept, pickup, and deliver.
- `tms-service-master/file-svc` owns REST file upload/download/delete behavior backed by MinIO and the `base_file` table.
- `file-service-master/file-svc` is a separate file service variant that also exposes a Dubbo implementation of `file-api`'s `FileClient`.

### Persistence and code patterns

- Entity classes use MyBatis-Flex `@Table` annotations and mapper interfaces under each service module's `mapper` package.
- Service modules scan mappers with `@MapperScan("com.yey.tms.*.mapper")`; the separate file service scans `com.yey.file.mapper`.
- DTOs are under `pojo/dto`, view objects under `pojo/vo`, converters under `converter`, REST controllers under `controller`, and business logic under `service` / `service/impl`.
- Knife4j OpenAPI dependencies are present on most backend service modules, but no central OpenAPI configuration file was found.

## GitNexus code intelligence

This project has a GitNexus index named `yey`. The current directory is not a Git repository, so the index was created with `--skip-git`; commit tracking and incremental update features are not available unless this folder is converted to a Git repository.

When refreshing the index for this folder, run:

```bash
npx gitnexus analyze --embeddings --skills --verbose --skip-git
```

Use GitNexus before modifying existing symbols:

- Before editing a function, class, or method, run impact analysis for the target symbol and report direct callers, affected flows, and risk level.
- Use `gitnexus_query` when exploring unfamiliar behavior, and `gitnexus_context` when you need callers/callees and execution-flow participation for a specific symbol.
- Before committing or summarizing broad code changes, run GitNexus change detection if available to confirm affected symbols and flows match expectations.

Useful resources:

- `gitnexus://repo/yey/context`
- `gitnexus://repo/yey/clusters`
- `gitnexus://repo/yey/processes`
- `gitnexus://repo/yey/process/{name}`
