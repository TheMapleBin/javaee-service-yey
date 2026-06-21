package com.yey.tms.user.config;

import com.alibaba.cloud.nacos.annotation.NacosConfig;
import lombok.Data;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @author yey
 * @since 2026-05-07
 */
@Data
@Component
@ConfigurationProperties(prefix = "role")
public class RoleProperties {

    @NacosConfig(dataId = "role.admin", group = "DEFAULT_GROUP")
    private RoleData admin;

    @NacosConfig(dataId = "role.driver", group = "DEFAULT_GROUP")
    private RoleData driver;

    @Data
    public static class RoleData {
        private Integer roleId;

        private String roleName;
    }
}

