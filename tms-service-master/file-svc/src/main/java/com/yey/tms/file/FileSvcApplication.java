package com.yey.tms.file;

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
public class FileSvcApplication {
    public static void main(String[] args) {
        SpringApplication.run(FileSvcApplication.class, args);
    }
}