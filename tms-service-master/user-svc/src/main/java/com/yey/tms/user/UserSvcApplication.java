package com.yey.tms.user;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * @author yey
 * @since 2026-03-05
 */
@SpringBootApplication
@ComponentScan("com.yey.tms")
@MapperScan("com.yey.tms.*.mapper")
public class UserSvcApplication {
    public static void main(String[] args) {
        SpringApplication.run(UserSvcApplication.class, args);
    }
}