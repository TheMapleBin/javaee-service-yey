package com.yey.tms.user.entity;

import com.mybatisflex.annotation.Table;
import com.yey.tms.database.BaseModel;
import com.yey.tms.database.CommonFieldSetter;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * TMS鍙告満琛?瀹炰綋绫汇€? *
 * @author yey
 * @since 2026-04-03
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Table(value = "base_driver", onInsert = CommonFieldSetter.class, onUpdate = CommonFieldSetter.class)
public class Driver extends BaseModel implements Serializable {

    @Serial
    private static final long serialVersionUID = 20260403L;

    /**
     * 鍏宠仈鐢ㄦ埛ID锛堝叧鑱攖ms_user琛ㄧ殑id锛?     */
    private Long userId;

    /**
     * 鍙告満濮撳悕
     */
    private String name;

    /**
     * 鎬у埆锛?锛氭湭鐭ワ紝1锛氱敺锛?锛氬コ锛?     */
    private Integer sex;

    /**
     * 鍑虹敓鏃ユ湡
     */
    private LocalDate birthday;

    /**
     * 椹鹃┒璇佸彿
     */
    private String drivingLicense;

    /**
     * 韬唤璇佸彿
     */
    private String identificationCard;

    /**
     * 杞︾墝鍙?     */
    private String licensePlateNumber;


}

