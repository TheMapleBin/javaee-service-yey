package com.yey.tms.system;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * @author yey
 * @since 2026-05-14
 */
@SpringBootApplication
@ComponentScan("com.yey.tms")
@MapperScan("com.yey.tms.*.mapper")
public class SystemSvcApplication {
    public static void main(String[] args) {
        SpringApplication.run(SystemSvcApplication.class, args);
    }
}