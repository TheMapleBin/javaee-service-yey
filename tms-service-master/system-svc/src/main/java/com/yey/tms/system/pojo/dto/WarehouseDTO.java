package com.yey.tms.system.pojo.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author yey
 * @since 2026-05-14
 */
@Data
public class WarehouseDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260514L;

    private Integer id;
    private String warehouseCode;
    private String warehouseName;
    private String province;
    private String city;
    private String district;
    private String address;
}