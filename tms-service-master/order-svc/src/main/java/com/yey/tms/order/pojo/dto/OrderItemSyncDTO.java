package com.yey.tms.order.pojo.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @author yey
 * @since 2026-04-02
 */
@Data
public class OrderItemSyncDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260402L;

    /**
     * ERP绯荤粺ID
     */
    private String erpId;

    /**
     * 璁㈠崟缂栫爜
     */
    private String orderCode;

    /**
     * 鐗╂枡缂栫爜
     */
    private String materialCode;

    /**
     * 鐗╂枡鍚嶇О
     */
    private String materialName;

    /**
     * 鏁伴噺
     */
    private Integer quantity;

    /**
     * 鍗曚綅
     */
    private String unit;

    /**
     * 鍗曚环
     */
    private BigDecimal unitPrice;

    /**
     * 鍒堕€犲晢
     */
    private String manufacturer;
}

