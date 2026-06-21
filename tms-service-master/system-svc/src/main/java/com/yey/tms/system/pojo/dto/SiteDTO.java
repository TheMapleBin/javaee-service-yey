package com.yey.tms.system.pojo.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @author yey
 * @since 2026-05-14
 */
@Data
public class SiteDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260514L;

    private Integer id;
    private String siteCode;
    private String siteName;
    private BigDecimal longitude;
    private BigDecimal latitude;
    private String province;
    private String city;
    private String district;
    private String address;
}