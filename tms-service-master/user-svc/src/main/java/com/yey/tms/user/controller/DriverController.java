package com.yey.tms.user.controller;

import com.yey.tms.common.ApiResponse;
import com.yey.tms.common.IdsRequest;
import com.yey.tms.common.PageResult;
import com.yey.tms.user.pojo.dto.AddDriverDTO;
import com.yey.tms.user.pojo.dto.DriverPageDTO;
import com.yey.tms.user.pojo.vo.DriverVO;
import com.yey.tms.user.service.DriverService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author yey
 * @since 2026-04-03
 */
@RestController
@Tag(name = "Driver APIs")
public class DriverController {
    private final DriverService driverService;

    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    @PostMapping({"/v1/driver/add", "/v1/driver", "/driver-add"})
    @Operation(summary = "Add driver")
    public ApiResponse<Integer> add(@RequestBody AddDriverDTO dto) {
        return ApiResponse.ok(driverService.add(dto));
    }

    @PostMapping({"/v1/driver/update", "/driver-update"})
    @Operation(summary = "Update driver")
    public ApiResponse<Void> update(@RequestBody AddDriverDTO dto) {
        driverService.update(dto);
        return ApiResponse.ok();
    }

    @PostMapping({"/v1/driver/delete", "/driver-delete"})
    @Operation(summary = "Delete driver")
    public ApiResponse<Void> delete(@RequestBody IdsRequest request) {
        driverService.delete(request);
        return ApiResponse.ok();
    }

    @GetMapping("/v1/driver/page")
    @Operation(summary = "Query driver page")
    public ApiResponse<PageResult<DriverVO>> page(DriverPageDTO dto) {
        return ApiResponse.ok(driverService.page(dto));
    }

    @PostMapping({"/v1/driver/page", "/driver-list"})
    @Operation(summary = "Query driver page")
    public ApiResponse<PageResult<DriverVO>> pageByBody(@RequestBody DriverPageDTO dto) {
        return ApiResponse.ok(driverService.page(dto));
    }
}