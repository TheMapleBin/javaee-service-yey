package com.yey.tms.file.service;

import com.mybatisflex.core.service.IService;
import com.yey.tms.file.entity.File;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * @author yey
 * @since 2026-05-14
 */
public interface FileService extends IService<File> {
    Integer upload(MultipartFile multipartFile);

    void saveFiles(List<Integer> ids, String moduleName, String moduleId);

    void download(Integer id, HttpServletResponse response);

    void delete(Integer id);
}