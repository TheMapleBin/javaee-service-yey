package com.yey.tms.user.pojo.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author yey
 * @since 2026-05-14
 */
@Data
public class UniqueCheckDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260514L;

    private String phone;
    private String tel;
    private String email;
    private Integer excludeId;

    public String effectiveTel() {
        return phone != null ? phone : tel;
    }
}