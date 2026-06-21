package com.yey.tms.order.pojo.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * @author yey
 * @since 2026-05-14
 */
@Data
public class DriverWaybillReceiveDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260514L;

    private String driverUsername;
    private String orderCode;
    private String province;
    private String city;
    private String district;
    private String address;
    private String longitude;
    private String latitude;
    private String remark;
    private List<Integer> images;
}