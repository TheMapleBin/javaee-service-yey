package com.yey.file.client;

import java.util.List;

/**
 * @author yey
 * @since 2026-05-14
 */
public interface FileClient {
    void saveFiles(List<Integer> fileIds, String moduleName, String primaryKey);
}
