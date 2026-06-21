package com.yey.tms.file.entity;

import com.mybatisflex.annotation.Table;
import com.yey.tms.database.BaseModel;
import com.yey.tms.database.CommonFieldSetter;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author yey
 * @since 2026-05-14
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Table(value = "base_file", onInsert = CommonFieldSetter.class, onUpdate = CommonFieldSetter.class)
public class File extends BaseModel implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260514L;

    private String originalFileName;
    private String storageFileName;
    private String moduleName;
    private String modulePrimaryKey;
    private String storagePrefix;
    private Long fileSize;
    private String contentType;
}