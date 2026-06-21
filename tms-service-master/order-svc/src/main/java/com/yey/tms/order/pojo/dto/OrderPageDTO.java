package com.yey.tms.order.pojo.dto;

import com.yey.tms.common.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * @author yey
 * @since 2026-05-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class OrderPageDTO extends PageQuery {
    @Serial
    private static final long serialVersionUID = 20260514L;

    private String orderCode;
    private String customer;
    private String orderStatus;
    private String keyword;
}