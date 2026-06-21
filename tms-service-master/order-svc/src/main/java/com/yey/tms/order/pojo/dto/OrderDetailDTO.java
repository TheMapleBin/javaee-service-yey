package com.yey.tms.order.pojo.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author yey
 * @since 2026-05-14
 */
@Data
public class OrderDetailDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260514L;

    private String orderCode;
}