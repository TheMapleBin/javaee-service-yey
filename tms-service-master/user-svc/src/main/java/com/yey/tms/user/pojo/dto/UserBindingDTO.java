package com.yey.tms.user.pojo.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author yey
 * @since 2026-04-02
 */
@Data
public class UserBindingDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260402L;

    @NotNull(message = "用户ID不能为空")
    private Integer id;
    private String phone;
    private String tel;
    private String email;

    public String effectiveTel() {
        return phone != null ? phone : tel;
    }
}