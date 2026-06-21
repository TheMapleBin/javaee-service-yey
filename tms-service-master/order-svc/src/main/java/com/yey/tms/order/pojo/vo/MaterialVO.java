package com.yey.tms.order.pojo.vo;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author yey
 * @since 2026-05-14
 */
@Data
public class MaterialVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260514L;

    private Integer id;
    private String materialCode;
    private String materialName;
    private String manufacturer;
    private String unit;
    private Integer totalQuantity;
    private BigDecimal avgUnitPrice;
    private Integer orderCount;
    private LocalDateTime updateTime;
}