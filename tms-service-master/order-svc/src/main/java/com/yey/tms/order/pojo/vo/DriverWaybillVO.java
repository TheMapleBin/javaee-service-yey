package com.yey.tms.order.pojo.vo;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * @author yey
 * @since 2026-05-14
 */
@Data
public class DriverWaybillVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260514L;

    private Long id;
    private String orderCode;
    private String customer;
    private String deliveryCity;
    private String deliveryAddress;
    private String status;
    private String receiveTime;
    private String latestActionType;
    private String latestActionTime;
    private String currentLocationText;
    private String longitude;
    private String latitude;
    private Integer imageCount;
    private String remark;
    private List<Integer> images = new ArrayList<>();
}