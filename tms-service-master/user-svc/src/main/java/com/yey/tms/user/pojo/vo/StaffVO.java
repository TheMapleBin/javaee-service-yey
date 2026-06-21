package com.yey.tms.user.pojo.vo;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @author yey
 * @since 2026-05-14
 */
@Data
public class StaffVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260514L;

    private Integer id;
    private Integer userId;
    private String name;
    private String phone;
    private Integer stationId;
    private String stationName;
    private Integer warehouseId;
    private String warehouseName;
    private Integer status;
    private LocalDateTime createTime;
}