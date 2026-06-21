package com.yey.tms.file.controller;

import com.yey.tms.common.ApiResponse;
import com.yey.tms.file.service.FileService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 * @author yey
 * @since 2026-05-14
 */
@RestController
@RequestMapping("/v1/file")
public class FileController {
    private final FileService fileService;

    public FileController(FileService fileService) {
        this.fileService = fileService;
    }

    @PostMapping({"/uploading", "/upload"})
    public ApiResponse<Integer> upload(@RequestParam("file") MultipartFile multipartFile) {
        return ApiResponse.ok(fileService.upload(multipartFile));
    }

    @GetMapping({"/downloading", "/preview"})
    public void download(@RequestParam("id") Integer id, HttpServletResponse response) {
        fileService.download(id, response);
    }

    @DeleteMapping
    public ApiResponse<Void> delete(@RequestParam("id") Integer id) {
        fileService.delete(id);
        return ApiResponse.ok();
    }
}