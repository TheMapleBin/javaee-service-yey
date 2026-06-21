package com.yey.tms.app.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.mybatisflex.core.service.IService;
import com.yey.tms.app.entity.AppCredential;

/**
 * @author yey
 * @since 2026-04-05
 */
public interface AppCredentialService extends IService<AppCredential> {
    AppCredential requireActiveByAppKey(String appKey);

    void verifySignature(String appKey, String signature, JsonNode payload);
}