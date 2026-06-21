package com.yey.tms.system.controller;

import com.yey.tms.common.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * @author yey
 * @since 2026-05-14
 */
@RestController
public class FrontendSupportController {
    @PostMapping("/get-card-list")
    public ApiResponse<Map<String, Object>> cardList() {
        return ApiResponse.ok(Map.of("list", List.of(
                card("待调度订单", 12, "ri:file-list-3-line"),
                card("在途运单", 8, "ri:truck-line"),
                card("可用司机", 16, "ri:user-star-line"),
                card("仓库数量", 5, "ri:building-2-line")
        )));
    }

    @GetMapping("/get-map-info")
    public ApiResponse<List<Map<String, Object>>> mapInfo() {
        return ApiResponse.ok(List.of(
                Map.of("name", "杭州站点", "lng", 120.1551, "lat", 30.2741),
                Map.of("name", "上海仓库", "lng", 121.4737, "lat", 31.2304)
        ));
    }

    private Map<String, Object> card(String title, int value, String icon) {
        return Map.of("title", title, "value", value, "icon", icon);
    }
}
