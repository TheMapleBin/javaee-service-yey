package com.yey.tms.system.service;

import com.mybatisflex.core.service.IService;
import com.yey.tms.common.IdsRequest;
import com.yey.tms.common.PageResult;
import com.yey.tms.system.entity.Warehouse;
import com.yey.tms.system.pojo.dto.WarehouseDTO;
import com.yey.tms.system.pojo.dto.WarehousePageDTO;

/**
 * @author yey
 * @since 2026-05-14
 */
public interface WarehouseService extends IService<Warehouse> {
    PageResult<Warehouse> page(WarehousePageDTO dto);

    Integer add(WarehouseDTO dto);

    void update(WarehouseDTO dto);

    void delete(IdsRequest request);
}