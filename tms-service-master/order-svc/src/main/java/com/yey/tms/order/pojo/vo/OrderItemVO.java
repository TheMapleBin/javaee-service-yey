package com.yey.tms.order.pojo.vo;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 订单明细VO
 * @author yey
 * @since 2026-06-03
 */
@Data
public class OrderItemVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260603L;

    private Integer id;
    private String materialCode;
    private String materialName;
    private Integer quantity;
    private String unit;
    private BigDecimal unitPrice;
}
