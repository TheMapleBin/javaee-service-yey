package com.yey.tms.system.controller;

import com.yey.tms.common.ApiResponse;
import com.yey.tms.common.IdsRequest;
import com.yey.tms.common.PageResult;
import com.yey.tms.system.entity.Site;
import com.yey.tms.system.entity.Warehouse;
import com.yey.tms.system.pojo.dto.SiteDTO;
import com.yey.tms.system.pojo.dto.SitePageDTO;
import com.yey.tms.system.pojo.dto.WarehouseDTO;
import com.yey.tms.system.pojo.dto.WarehousePageDTO;
import com.yey.tms.system.service.SiteService;
import com.yey.tms.system.service.WarehouseService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author yey
 * @since 2026-05-14
 */
@RestController
@Tag(name = "System management APIs")
public class SystemManagementController {
    private final SiteService siteService;
    private final WarehouseService warehouseService;

    public SystemManagementController(SiteService siteService, WarehouseService warehouseService) {
        this.siteService = siteService;
        this.warehouseService = warehouseService;
    }

    @PostMapping({"/v1/site/page", "/site-list"})
    public ApiResponse<PageResult<Site>> sitePage(@RequestBody SitePageDTO dto) {
        return ApiResponse.ok(siteService.page(dto));
    }

    @PostMapping({"/v1/site/add", "/site-add"})
    public ApiResponse<Integer> addSite(@RequestBody SiteDTO dto) {
        return ApiResponse.ok(siteService.add(dto));
    }

    @PostMapping({"/v1/site/update", "/site-update"})
    public ApiResponse<Void> updateSite(@RequestBody SiteDTO dto) {
        siteService.update(dto);
        return ApiResponse.ok();
    }

    @PostMapping({"/v1/site/delete", "/site-delete"})
    public ApiResponse<Void> deleteSite(@RequestBody IdsRequest request) {
        siteService.delete(request);
        return ApiResponse.ok();
    }

    @PostMapping({"/v1/warehouse/page", "/warehouse-list"})
    public ApiResponse<PageResult<Warehouse>> warehousePage(@RequestBody WarehousePageDTO dto) {
        return ApiResponse.ok(warehouseService.page(dto));
    }

    @PostMapping({"/v1/warehouse/add", "/warehouse-add"})
    public ApiResponse<Integer> addWarehouse(@RequestBody WarehouseDTO dto) {
        return ApiResponse.ok(warehouseService.add(dto));
    }

    @PostMapping({"/v1/warehouse/update", "/warehouse-update"})
    public ApiResponse<Void> updateWarehouse(@RequestBody WarehouseDTO dto) {
        warehouseService.update(dto);
        return ApiResponse.ok();
    }

    @PostMapping({"/v1/warehouse/delete", "/warehouse-delete"})
    public ApiResponse<Void> deleteWarehouse(@RequestBody IdsRequest request) {
        warehouseService.delete(request);
        return ApiResponse.ok();
    }
}