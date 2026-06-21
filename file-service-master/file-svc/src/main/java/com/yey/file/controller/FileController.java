package com.yey.file.controller;

import com.yey.file.pojo.vo.FileVO;
import com.yey.file.service.FileService;
import com.yey.tms.common.ApiResponse;
import com.yey.tms.common.PageQuery;
import com.yey.tms.common.PageResult;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

/**
 * @author yey
 * @since 2026-04-16
 */
@RestController
@RequestMapping("/v1/file")
public class FileController {
    private final FileService fileService;

    public FileController(FileService fileService) {
        this.fileService = fileService;
    }

    @PostMapping("/uploading")
    public ApiResponse<Integer> upload(@RequestParam("file") MultipartFile multipartFile) {
        return ApiResponse.ok(fileService.upload(multipartFile));
    }

    @GetMapping("/downloading")
    public void download(@RequestParam("id") Integer id, HttpServletResponse response) {
        fileService.download(id, response);
    }

    @DeleteMapping
    public ApiResponse<Void> delete(@RequestParam("id") Integer id) {
        fileService.delete(id);
        return ApiResponse.ok();
    }

    @PostMapping("/page")
    public ApiResponse<PageResult<FileVO>> page(@RequestBody PageQuery query) {
        return ApiResponse.ok(fileService.pageFiles(query));
    }
}
