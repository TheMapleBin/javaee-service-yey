package com.yey.file.service.impl;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yey.file.config.MinioProperties;
import com.yey.file.entity.File;
import com.yey.file.mapper.FileMapper;
import com.yey.file.pojo.vo.FileVO;
import com.yey.file.service.FileService;
import com.yey.tms.common.PageQuery;
import com.yey.tms.common.PageResult;
import io.minio.*;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;

/**
 * 文件管理表 服务层实现。
 *
 * @author yey
 * @since 2026-04-16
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
        LocalDate now = LocalDate.now();
        String prefix = now.getYear() + "/" + now.getMonthValue() + "/" + now.getDayOfMonth();
        File file = File.builder()
                .originalFileName(multipartFile.getOriginalFilename())
                .storagePrefix(prefix)
                .storageFileName(prefix + "/" + multipartFile.getOriginalFilename())
                .fileSize(multipartFile.getSize())
                .contentType(multipartFile.getContentType()).build();
        save(file);
        try {
            client.putObject(PutObjectArgs.builder()
                    .bucket(properties.getBucketName())
                    .object(file.getStorageFileName())
                    .stream(multipartFile.getInputStream(), multipartFile.getSize(), 0L)
                    .build());
        } catch (Exception e) {
            throw new RuntimeException("上传文件异常");
        }
        return file.getId();
    }

    @Override
    public void saveFiles(List<Integer> ids, String moduleName, String moduleId) {
        ids.forEach(id -> {
            File file = getById(id);
            Assert.notNull(file, "文件不存在");
            if (StringUtils.hasText(file.getModuleName()) || StringUtils.hasText(file.getModulePrimaryKey())) {
                throw new IllegalArgumentException("文件已被其他数据绑定");
            }
            file.setModuleName(moduleName);
            file.setModulePrimaryKey(moduleId);
            updateById(file);
        });
    }

    @Override
    public void download(Integer id, HttpServletResponse response) {
        File file = getById(id);
        Assert.notNull(file, "文件不存在");
        try {
            GetObjectResponse object = client.getObject(GetObjectArgs.builder()
                    .bucket(properties.getBucketName())
                    .object(file.getStorageFileName()).build());
            byte[] bytes = object.readAllBytes();
            ServletOutputStream outputStream = response.getOutputStream();
            response.setContentType(file.getContentType());
            response.setContentLength(bytes.length);
            response.setCharacterEncoding(StandardCharsets.UTF_8.name());
            outputStream.write(bytes);
        } catch (Exception e) {
            throw new RuntimeException("下载文件异常", e);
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
                    .object(file.getStorageFileName()).build());
        } catch (Exception e) {
            throw new RuntimeException("删除文件异常", e);
        }
    }

    @Override
    public PageResult<FileVO> pageFiles(PageQuery query) {
        Page<File> page = mapper.paginate(
                Page.of(query.safePageNumber(), query.safePageSize()),
                QueryWrapper.create().orderBy("create_time", false)
        );
        List<FileVO> vos = page.getRecords().stream().map(f -> {
            FileVO vo = new FileVO();
            vo.setId(f.getId());
            vo.setOriginalFileName(f.getOriginalFileName());
            vo.setStorageFileName(f.getStorageFileName());
            vo.setModuleName(f.getModuleName());
            vo.setModulePrimaryKey(f.getModulePrimaryKey());
            vo.setFileSize(f.getFileSize());
            vo.setContentType(f.getContentType());
            vo.setCreateTime(f.getCreateTime());
            return vo;
        }).toList();
        return PageResult.of(vos, page.getTotalRow(), query.safePageSize(), query.safePageNumber());
    }
}
