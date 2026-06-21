package com.yey.tms.app.entity;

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
 * @since 2026-04-05
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Table(value = "base_app_credential", onInsert = CommonFieldSetter.class, onUpdate = CommonFieldSetter.class)
public class AppCredential extends BaseModel implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260408L;

    private String appName;
    private String appKey;
    private String appSecret;
    private Boolean status;
}