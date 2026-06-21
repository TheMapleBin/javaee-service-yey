package com.yey.tms.order.pojo.vo;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 订单详情VO - 含关联明细
 * @author yey
 * @since 2026-06-03
 */
@Data
public class OrderDetailVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260603L;

    private Integer id;
    private String orderCode;
    private String customer;
    private LocalDate orderDate;
    private String orderStatus;
    private String carrierCompany;
    private LocalDate deliveryDate;
    private String warehouseCode;
    private String deliveryProvince;
    private String deliveryCity;
    private String deliveryDistrict;
    private String deliveryAddress;
    private String deliveryTel;
    private Integer quantity;
    private LocalDateTime createTime;
    private List<OrderItemVO> items;
}
