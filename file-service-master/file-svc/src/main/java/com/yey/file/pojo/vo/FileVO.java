package com.yey.file.pojo.vo;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 文件VO
 *
 * @author yey
 * @since 2026-05-14
 */
@Data
public class FileVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260514L;

    private Integer id;
    private String originalFileName;
    private String storageFileName;
    private String moduleName;
    private String modulePrimaryKey;
    private Long fileSize;
    private String contentType;
    private LocalDateTime createTime;
}
