package com.yey.tms.order.entity;

import com.mybatisflex.annotation.Table;
import com.yey.tms.database.BaseModel;
import com.yey.tms.database.CommonFieldSetter;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * 璁㈠崟琛?瀹炰綋绫汇€? *
 * @author yey
 * @since 2026-04-02
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Table(value = "tms_order", onInsert = CommonFieldSetter.class, onUpdate = CommonFieldSetter.class)
public class Order extends BaseModel implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * ERP绯荤粺ID
     */
    private String erpId;

    /**
     * 璁㈠崟缂栫爜
     */
    private String orderCode;

    /**
     * 瀹㈡埛鍚嶇О
     */
    private String customer;

    /**
     * 璁㈠崟鏃ユ湡
     */
    private LocalDate orderDate;

    /**
     * 璁㈠崟鐘舵€?     */
    private String orderStatus;

    /**
     * 鎵胯繍鍏徃
     */
    private String carrierCompany;

    /**
     * 鍙戣揣鏃ユ湡
     */
    private LocalDate deliveryDate;

    /**
     * 浠撳簱缂栫爜
     */
    private String warehouseCode;

    /**
     * 鏀惰揣鐪佷唤
     */
    private String deliveryProvince;

    /**
     * 鏀惰揣鍩庡競
     */
    private String deliveryCity;

    /**
     * 鏀惰揣鍖?鍘匡紙瀛楁鍚嶄繚鎸佸師鏍凤級
     */
    private String deliveryDistrict;

    /**
     * 鏀惰揣璇︾粏鍦板潃锛堝瓧娈靛悕淇濇寔鍘熸牱锛?     */
    private String deliveryAddress;

    /**
     * 鏀惰揣鑱旂郴鐢佃瘽
     */
    private String deliveryTel;

    /**
     * 鏁伴噺
     */
    private Integer quantity;

}

