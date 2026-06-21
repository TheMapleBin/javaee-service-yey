package com.yey.tms.user.pojo.vo;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * @author yey
 * @since 2026-04-09
 */
@Data
public class DriverVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260409L;

    private Integer id;
    private Long userId;
    private String name;
    private String username;
    private String phone;
    private String tel;
    private String email;
    private Integer sex;
    private LocalDate birthday;
    private String drivingLicense;
    private String licenseNo;
    private String identificationCard;
    private String licensePlateNumber;
    private String vehiclePlate;
    private Integer status;
    private LocalDateTime createTime;
}