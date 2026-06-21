package com.yey.file.service.client;

import com.yey.file.client.FileClient;
import com.yey.file.entity.File;
import com.yey.file.service.FileService;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;

import java.util.List;

/**
 * @author yey
 * @since 2026-05-14
 */
@DubboService
public class FileClientImpl implements FileClient {
    private final FileService fileService;

    public FileClientImpl(FileService fileService) {
        this.fileService = fileService;
    }

    @Override
    @Transactional
    public void saveFiles(List<Integer> fileIds, String moduleName, String primaryKey) {
        fileIds.forEach(id -> {
            File file = fileService.getById(id);
            Assert.notNull(file, "文件不存在，ID：" + id);
            if (StringUtils.isNotBlank(file.getModuleName()) || StringUtils.isNotBlank(file.getModulePrimaryKey())) {
                throw new IllegalArgumentException("文件已被其他数据绑定，ID：" + id);
            }
            file.setModuleName(moduleName);
            file.setModulePrimaryKey(primaryKey);
            fileService.updateById(file);
        });
    }
}
