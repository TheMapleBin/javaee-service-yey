package com.yey.tms.file.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yey.tms.file.config.MinioProperties;
import com.yey.tms.file.entity.File;
import com.yey.tms.file.mapper.FileMapper;
import com.yey.tms.file.service.FileService;
import io.minio.GetObjectArgs;
import io.minio.GetObjectResponse;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import io.minio.RemoveObjectArgs;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

/**
 * @author yey
 * @since 2026-05-14
 */
@Service
public class FileServiceImpl extends ServiceImpl<FileMapper, File> implements FileService {
    private final MinioClient client;
    private final MinioProperties properties;

    public FileServiceImpl(MinioClient client, MinioProperties properties) {
        this.client = client;
        this.properties = properties;
    }

    @Override
    @Transactional
    public Integer upload(MultipartFile multipartFile) {
        if (multipartFile == null || multipartFile.isEmpty()) {
            throw new IllegalArgumentException("File must not be empty");
        }
        String prefix = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy/MM/dd"));
        String originalFileName = normalizeFileName(multipartFile.getOriginalFilename());
        String storageFileName = prefix + "/" + UUID.randomUUID().toString().replace("-", "") + "-" + originalFileName;
        String contentType = StringUtils.hasText(multipartFile.getContentType()) ? multipartFile.getContentType() : "application/octet-stream";
        File file = File.builder()
                .originalFileName(originalFileName)
                .storagePrefix(prefix)
                .storageFileName(storageFileName)
                .fileSize(multipartFile.getSize())
                .contentType(contentType)
                .build();
        save(file);
        try {
            client.putObject(PutObjectArgs.builder()
                    .bucket(properties.getBucketName())
                    .object(file.getStorageFileName())
                    .stream(multipartFile.getInputStream(), multipartFile.getSize(), -1L)
                    .contentType(contentType)
                    .build());
        } catch (Exception ex) {
            throw new IllegalStateException("File upload failed", ex);
        }
        return file.getId();
    }

    @Override
    public void saveFiles(List<Integer> ids, String moduleName, String moduleId) {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        for (Integer id : ids) {
            File file = getById(id);
            if (file == null) {
                throw new IllegalArgumentException("File does not exist: " + id);
            }
            if (StringUtils.hasText(file.getModuleName()) || StringUtils.hasText(file.getModulePrimaryKey())) {
                throw new IllegalArgumentException("File has already been bound: " + id);
            }
            file.setModuleName(moduleName);
            file.setModulePrimaryKey(moduleId);
            updateById(file);
        }
    }

    @Override
    public void download(Integer id, HttpServletResponse response) {
        File file = getById(id);
        if (file == null) {
            throw new IllegalArgumentException("File does not exist: " + id);
        }
        try (GetObjectResponse object = client.getObject(GetObjectArgs.builder()
                .bucket(properties.getBucketName())
                .object(file.getStorageFileName())
                .build())) {
            byte[] bytes = object.readAllBytes();
            response.setContentType(file.getContentType());
            response.setContentLength(bytes.length);
            response.setCharacterEncoding(StandardCharsets.UTF_8.name());
            ServletOutputStream outputStream = response.getOutputStream();
            outputStream.write(bytes);
        } catch (Exception ex) {
            throw new IllegalStateException("File download failed", ex);
        }
    }

    @Override
    public void delete(Integer id) {
        File file = getById(id);
        if (file == null) {
            return;
        }
        removeById(id);
        try {
            client.removeObject(RemoveObjectArgs.builder()
                    .bucket(properties.getBucketName())
                    .object(file.getStorageFileName())
                    .build());
        } catch (Exception ex) {
            throw new IllegalStateException("File delete failed", ex);
        }
    }

    private String normalizeFileName(String originalFileName) {
        if (!StringUtils.hasText(originalFileName)) {
            return "file";
        }
        return originalFileName.replace("\\", "_").replace("/", "_").trim();
    }
}
