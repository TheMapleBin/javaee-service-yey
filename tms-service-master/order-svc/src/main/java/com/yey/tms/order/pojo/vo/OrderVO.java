package com.yey.tms.order.pojo.vo;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 订单列表VO
 * @author yey
 * @since 2026-06-03
 */
@Data
public class OrderVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260603L;

    private Integer id;
    private String orderCode;
    private String customer;
    private String orderStatus;
    private String deliveryCity;
    private String deliveryAddress;
    private Integer quantity;
    private LocalDateTime createTime;
}
