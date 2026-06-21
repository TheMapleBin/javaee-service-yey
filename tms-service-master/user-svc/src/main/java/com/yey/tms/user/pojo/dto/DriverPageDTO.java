package com.yey.tms.user.pojo.dto;

import com.yey.tms.common.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * @author yey
 * @since 2026-04-09
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class DriverPageDTO extends PageQuery {
    @Serial
    private static final long serialVersionUID = 20260409L;

    private String name;
    private String phone;
    private String keyword;
    private String drivingLicense;
    private String licenseNo;
    private Integer status;
}