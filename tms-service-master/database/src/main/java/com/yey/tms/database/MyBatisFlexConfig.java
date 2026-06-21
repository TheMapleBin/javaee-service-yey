package com.yey.tms.database;

import com.mybatisflex.core.audit.AuditManager;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;

/**
 * @author yey
 * @since 2026-03-19
 */
@Slf4j
@Configuration
public class MyBatisFlexConfig {
    public MyBatisFlexConfig() {
        AuditManager.setAuditEnable(true);
        AuditManager.setMessageCollector(auditMessage -> {
            log.info("鎵цSQL:{}, 鑰楁椂:{}ms", auditMessage.getFullSql(), auditMessage.getElapsedTime());
        });
    }
}

