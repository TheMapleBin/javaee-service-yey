package com.yey.tms.user.entity;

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
@Table(value = "rel_site_staff", onInsert = CommonFieldSetter.class, onUpdate = CommonFieldSetter.class)
public class SiteStaff extends BaseModel implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260514L;

    private Integer userId;
    private Integer siteId;
}