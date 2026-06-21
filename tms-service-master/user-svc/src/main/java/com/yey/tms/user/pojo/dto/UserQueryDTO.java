package com.yey.tms.user.pojo.dto;

import com.yey.tms.common.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * @author yey
 * @since 2026-03-05
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class UserQueryDTO extends PageQuery {
    @Serial
    private static final long serialVersionUID = 20260305L;

    private String username;
    private String phone;
    private String tel;
    private String email;
    private String keyword;
    private Integer status;
}