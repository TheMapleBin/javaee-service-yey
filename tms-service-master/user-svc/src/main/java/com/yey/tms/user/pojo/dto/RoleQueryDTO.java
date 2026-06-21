package com.yey.tms.user.pojo.dto;

import com.yey.tms.common.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * @author yey
 * @since 2026-05-14
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class RoleQueryDTO extends PageQuery {
    @Serial
    private static final long serialVersionUID = 20260514L;

    private String name;
    private String code;
}