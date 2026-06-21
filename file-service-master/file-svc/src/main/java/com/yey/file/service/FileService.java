package com.yey.file.service;

import com.mybatisflex.core.service.IService;
import com.yey.file.entity.File;
import com.yey.file.pojo.vo.FileVO;
import com.yey.tms.common.PageQuery;
import com.yey.tms.common.PageResult;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 文件管理表 服务层。
 *
 * @author yey
 * @since 2026-04-16
 */
public interface FileService extends IService<File> {

    Integer upload(MultipartFile multipartFile);

    void saveFiles(List<Integer> ids, String moduleName, String moduleId);

    void download(Integer id, HttpServletResponse response);

    void delete(Integer id);

    PageResult<FileVO> pageFiles(PageQuery query);
}
