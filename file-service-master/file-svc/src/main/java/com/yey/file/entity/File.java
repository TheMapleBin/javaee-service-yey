package com.yey.file.entity;

import com.mybatisflex.annotation.Table;
import com.yey.tms.database.BaseModel;
import com.yey.tms.database.CommonFieldSetter;
import lombok.*;

import java.io.Serializable;

/**
 * 文件管理表 实体类。
 *
 * @author yey
 * @since 2026-04-16
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Table(value = "base_file", onInsert = CommonFieldSetter.class, onUpdate = CommonFieldSetter.class)
public class File extends BaseModel implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 原始文件名
     */
    private String originalFileName;

    /**
     * 存储文件名
     */
    private String storageFileName;

    /**
     * 模块名称
     */
    private String moduleName;

    /**
     * 模块主键
     */
    private String modulePrimaryKey;

    /**
     * 存储前缀
     */
    private String storagePrefix;

    /**
     * 文件大小（字节）
     */
    private Long fileSize;

    /**
     * 内容类型
     */
    private String contentType;

}
