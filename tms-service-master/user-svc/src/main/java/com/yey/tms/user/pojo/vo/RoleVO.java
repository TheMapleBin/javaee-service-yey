package com.yey.tms.user.pojo.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @author yey
 * @since 2026-05-14
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoleVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260514L;

    private Integer id;
    private String name;
    private String code;
    private LocalDateTime createTime;
}