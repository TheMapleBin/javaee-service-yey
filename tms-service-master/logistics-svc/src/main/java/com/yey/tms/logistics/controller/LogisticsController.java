package com.yey.tms.logistics.controller;

import com.yey.tms.common.ApiResponse;
import com.yey.tms.common.PageQuery;
import com.yey.tms.common.PageResult;
import com.yey.tms.logistics.entity.LogisticsRecord;
import com.yey.tms.logistics.service.LogisticsRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 物流管理
 *
 * @author yey
 * @since 2026-05-14
 */
@RestController
@Validated
@Tag(name = "Logistics APIs")
public class LogisticsController {
    private final LogisticsRecordService logisticsRecordService;

    public LogisticsController(LogisticsRecordService logisticsRecordService) {
        this.logisticsRecordService = logisticsRecordService;
    }

    @PostMapping("/v1/logistics/page")
    @Operation(summary = "分页查询物流记录")
    public ApiResponse<PageResult<LogisticsRecord>> page(@RequestBody PageQuery query) {
        return ApiResponse.ok(logisticsRecordService.page(query));
    }

    @GetMapping("/v1/logistics/{id}")
    @Operation(summary = "查询物流记录详情")
    public ApiResponse<LogisticsRecord> detail(@PathVariable Integer id) {
        return ApiResponse.ok(logisticsRecordService.getById(id));
    }

    @PostMapping("/v1/logistics/accept")
    @Operation(summary = "接单")
    public ApiResponse<Void> accept(@RequestParam Integer orderId, @RequestParam Integer driverId) {
        logisticsRecordService.accept(orderId, driverId);
        return ApiResponse.ok();
    }

    @PutMapping("/v1/logistics/{id}/pickup")
    @Operation(summary = "取货")
    public ApiResponse<Void> pickup(@PathVariable Integer id, @RequestParam String location) {
        logisticsRecordService.pickup(id, location);
        return ApiResponse.ok();
    }

    @PutMapping("/v1/logistics/{id}/deliver")
    @Operation(summary = "签收")
    public ApiResponse<Void> deliver(@PathVariable Integer id,
                                     @RequestParam String location,
                                     @RequestParam String remark) {
        logisticsRecordService.deliver(id, location, remark);
        return ApiResponse.ok();
    }
}
