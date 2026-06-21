package com.yey.tms.logistics;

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
public class LogisticsSvcApplication {
    public static void main(String[] args) {
        SpringApplication.run(LogisticsSvcApplication.class, args);
    }
}
