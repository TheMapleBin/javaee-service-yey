package com.yey.tms.logistics.entity;

import com.mybatisflex.annotation.Table;
import com.yey.tms.database.BaseModel;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 物流记录
 *
 * @author yey
 * @since 2026-05-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Table("base_logistics_record")
public class LogisticsRecord extends BaseModel {
    private Integer orderId;
    private Integer driverId;
    private String action;
    private String remark;
    private String location;
    private Integer status;
}
