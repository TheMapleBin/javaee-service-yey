package com.yey.tms.user.pojo.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * @author yey
 * @since 2026-04-03
 */
@Data
public class AddDriverDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260403L;

    private Integer id;
    private Integer userId;
    private String name;
    private String phone;
    private Integer sex;
    private LocalDate birthday;
    private String drivingLicense;
    private String licenseNo;
    private String identificationCard;
    private String licensePlateNumber;
    private String vehiclePlate;
    private Integer status;

    public String effectiveLicenseNo() {
        return licenseNo != null ? licenseNo : drivingLicense;
    }

    public String effectiveVehiclePlate() {
        return vehiclePlate != null ? vehiclePlate : licensePlateNumber;
    }
}