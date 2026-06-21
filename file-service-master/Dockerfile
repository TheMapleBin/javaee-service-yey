FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY file-svc/target/file-svc-1.0-SNAPSHOT.jar app.jar
EXPOSE 8084 50054
ENTRYPOINT ["java", "-jar", "app.jar"]
