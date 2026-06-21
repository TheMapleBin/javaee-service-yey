package com.yey.tms.system.pojo.dto;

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
public class WarehousePageDTO extends PageQuery {
    @Serial
    private static final long serialVersionUID = 20260514L;

    private String warehouseCode;
    private String warehouseName;
    private String keyword;
}