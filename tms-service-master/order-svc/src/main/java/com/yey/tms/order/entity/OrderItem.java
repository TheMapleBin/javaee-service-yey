package com.yey.tms.order.entity;

import com.mybatisflex.annotation.Table;
import com.yey.tms.database.BaseModel;
import com.yey.tms.database.CommonFieldSetter;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 璁㈠崟鏄庣粏琛?瀹炰綋绫汇€? *
 * @author yey
 * @since 2026-04-02
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Table(value = "tms_order_item", onInsert = CommonFieldSetter.class, onUpdate = CommonFieldSetter.class)
public class OrderItem extends BaseModel implements Serializable {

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
     * 鐗╂枡缂栫爜
     */
    private String materialCode;

    /**
     * 鐗╂枡鍚嶇О
     */
    private String materialName;

    /**
     * 鏁伴噺
     */
    private Integer quantity;

    /**
     * 鍗曚綅
     */
    private String unit;

    /**
     * 鍗曚环
     */
    private BigDecimal unitPrice;

    /**
     * 鍒堕€犲晢
     */
    private String manufacturer;

}

