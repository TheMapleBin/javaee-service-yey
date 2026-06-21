package com.yey.tms.user.controller;

import com.yey.tms.common.ApiResponse;
import com.yey.tms.common.IdsRequest;
import com.yey.tms.common.PageResult;
import com.yey.tms.user.pojo.dto.StaffDTO;
import com.yey.tms.user.pojo.dto.StaffPageDTO;
import com.yey.tms.user.pojo.vo.StaffVO;
import com.yey.tms.user.service.StaffService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author yey
 * @since 2026-05-14
 */
@RestController
@Tag(name = "Staff APIs")
public class StaffController {
    private final StaffService staffService;

    public StaffController(StaffService staffService) {
        this.staffService = staffService;
    }

    @PostMapping({"/v1/station-staff/page", "/station-staff-list"})
    public ApiResponse<PageResult<StaffVO>> stationPage(@RequestBody StaffPageDTO dto) {
        return ApiResponse.ok(staffService.stationPage(dto));
    }

    @PostMapping({"/v1/station-staff/add", "/station-staff-add"})
    public ApiResponse<Void> addStation(@RequestBody StaffDTO dto) {
        staffService.addStation(dto);
        return ApiResponse.ok();
    }

    @PostMapping({"/v1/station-staff/update", "/station-staff-update"})
    public ApiResponse<Void> updateStation(@RequestBody StaffDTO dto) {
        staffService.updateStation(dto);
        return ApiResponse.ok();
    }

    @PostMapping({"/v1/station-staff/delete", "/station-staff-delete"})
    public ApiResponse<Void> deleteStation(@RequestBody IdsRequest request) {
        staffService.deleteStation(request);
        return ApiResponse.ok();
    }

    @PostMapping({"/v1/warehouse-staff/page", "/warehouse-staff-list"})
    public ApiResponse<PageResult<StaffVO>> warehousePage(@RequestBody StaffPageDTO dto) {
        return ApiResponse.ok(staffService.warehousePage(dto));
    }

    @PostMapping({"/v1/warehouse-staff/add", "/warehouse-staff-add"})
    public ApiResponse<Void> addWarehouse(@RequestBody StaffDTO dto) {
        staffService.addWarehouse(dto);
        return ApiResponse.ok();
    }

    @PostMapping({"/v1/warehouse-staff/update", "/warehouse-staff-update"})
    public ApiResponse<Void> updateWarehouse(@RequestBody StaffDTO dto) {
        staffService.updateWarehouse(dto);
        return ApiResponse.ok();
    }

    @PostMapping({"/v1/warehouse-staff/delete", "/warehouse-staff-delete"})
    public ApiResponse<Void> deleteWarehouse(@RequestBody IdsRequest request) {
        staffService.deleteWarehouse(request);
        return ApiResponse.ok();
    }
}