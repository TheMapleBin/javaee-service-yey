package com.yey.tms.system.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yey.tms.common.IdsRequest;
import com.yey.tms.common.PageResult;
import com.yey.tms.system.entity.Warehouse;
import com.yey.tms.system.mapper.WarehouseMapper;
import com.yey.tms.system.pojo.dto.WarehouseDTO;
import com.yey.tms.system.pojo.dto.WarehousePageDTO;
import com.yey.tms.system.service.WarehouseService;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * @author yey
 * @since 2026-05-14
 */
@Service
public class WarehouseServiceImpl extends ServiceImpl<WarehouseMapper, Warehouse> implements WarehouseService {
    @Override
    public PageResult<Warehouse> page(WarehousePageDTO dto) {
        List<Warehouse> filtered = list().stream()
                .filter(warehouse -> contains(warehouse.getWarehouseCode(), dto.getWarehouseCode()))
                .filter(warehouse -> contains(warehouse.getWarehouseName(), dto.getWarehouseName()))
                .filter(warehouse -> keyword(warehouse, dto.getKeyword()))
                .toList();
        return page(filtered, dto.safePageNumber(), dto.safePageSize());
    }

    @Override
    public Integer add(WarehouseDTO dto) {
        Warehouse warehouse = new Warehouse();
        copy(dto, warehouse);
        save(warehouse);
        return warehouse.getId();
    }

    @Override
    public void update(WarehouseDTO dto) {
        if (dto.getId() == null) {
            throw new IllegalArgumentException("仓库ID不能为空");
        }
        Warehouse warehouse = getById(dto.getId());
        if (warehouse == null) {
            throw new IllegalArgumentException("仓库不存在");
        }
        copy(dto, warehouse);
        updateById(warehouse);
    }

    @Override
    public void delete(IdsRequest request) {
        List<Integer> ids = request.normalizedIds();
        if (CollectionUtils.isEmpty(ids)) {
            throw new IllegalArgumentException("请选择要删除的仓库");
        }
        ids.forEach(this::removeById);
    }

    private void copy(WarehouseDTO dto, Warehouse warehouse) {
        warehouse.setWarehouseCode(trimToNull(dto.getWarehouseCode()));
        warehouse.setWarehouseName(trimToNull(dto.getWarehouseName()));
        warehouse.setProvince(trimToNull(dto.getProvince()));
        warehouse.setCity(trimToNull(dto.getCity()));
        warehouse.setDistrict(trimToNull(dto.getDistrict()));
        warehouse.setAddress(trimToNull(dto.getAddress()));
    }

    private boolean keyword(Warehouse warehouse, String keyword) {
        return !StringUtils.hasText(keyword)
                || contains(warehouse.getWarehouseCode(), keyword)
                || contains(warehouse.getWarehouseName(), keyword)
                || contains(warehouse.getAddress(), keyword);
    }

    private boolean contains(String source, String keyword) {
        return !StringUtils.hasText(keyword) || (source != null && source.contains(keyword));
    }

    private String trimToNull(String value) {
        return StringUtils.hasText(value) ? value.trim() : null;
    }

    private PageResult<Warehouse> page(List<Warehouse> list, int pageNumber, int pageSize) {
        int from = Math.min((pageNumber - 1) * pageSize, list.size());
        int to = Math.min(from + pageSize, list.size());
        return PageResult.of(list.subList(from, to), list.size(), pageSize, pageNumber);
    }
}