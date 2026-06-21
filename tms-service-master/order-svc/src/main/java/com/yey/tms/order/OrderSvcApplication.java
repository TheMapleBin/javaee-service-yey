package com.yey.tms.order;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * @author yey
 * @since 2026-04-02
 */
@SpringBootApplication
@ComponentScan("com.yey.tms")
@MapperScan("com.yey.tms.*.mapper")
public class OrderSvcApplication {
    public static void main(String[] args) {
        SpringApplication.run(OrderSvcApplication.class, args);
    }
}