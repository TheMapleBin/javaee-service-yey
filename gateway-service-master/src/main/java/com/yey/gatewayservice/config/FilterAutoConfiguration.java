package com.yey.gatewayservice.config;

import com.yey.gatewayservice.filter.CustomFilterFunctions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author yey
 * @since 2026-05-21
 */
@Configuration
public class FilterAutoConfiguration {
    @Bean
    public CustomFilterFunctions.FilterSupplier customFilterFunctionsSupplier() {
        return new CustomFilterFunctions.FilterSupplier();
    }
}
