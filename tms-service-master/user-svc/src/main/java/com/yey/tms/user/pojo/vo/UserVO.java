package com.yey.tms.user.pojo.vo;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @author yey
 * @since 2026-03-05
 */
@Data
public class UserVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260305L;

    private Integer id;
    private String username;
    private String phone;
    private String tel;
    private String email;
    private Integer roleId;
    private String role;
    private Integer status;
    private LocalDateTime createTime;
}