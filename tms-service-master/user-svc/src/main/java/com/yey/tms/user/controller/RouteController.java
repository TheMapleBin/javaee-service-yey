package com.yey.tms.user.controller;

import com.yey.tms.common.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * @author yey
 * @since 2026-05-14
 */
@RestController
public class RouteController {
    @GetMapping("/get-async-routes")
    public ApiResponse<List<Map<String, Object>>> asyncRoutes() {
        return ApiResponse.ok(List.of(
                route("/user-management", "ri:user-3-line", "用户管理", 1, List.of(
                        child("/user-management/user", "user-management/user/index", "UserMgmt", "ri:admin-line", "用户管理"),
                        child("/user-management/driver", "user-management/driver/index", "DriverMgmt", "ri:car-line", "司机管理"),
                        child("/user-management/station-staff", "user-management/station-staff/index", "StationStaffMgmt", "ri:map-pin-user-line", "站点员工管理"),
                        child("/user-management/warehouse-staff", "user-management/warehouse-staff/index", "WarehouseStaffMgmt", "ri:store-2-line", "仓管员工管理"),
                        child("/user-management/role", "user-management/role/index", "RoleMgmt", "ri:user-settings-line", "角色管理")
                )),
                route("/order-management", "ri:file-list-3-line", "订单管理", 2, List.of(
                        child("/order-management/order", "order-management/order/index", "OrderMgmt", "ri:shopping-cart-2-line", "订单管理"),
                        child("/order-management/material", "order-management/material/index", "MaterialMgmt", "ri:archive-line", "物料管理")
                )),
                route("/driver-terminal", "ri:truck-line", "司机端", 3, List.of(
                        child("/driver-terminal/index", "driver-terminal/index", "DriverTerminal", "ri:smartphone-line", "司机端")
                )),
                route("/system-management", "ri:settings-3-line", "系统管理", 4, List.of(
                        child("/system-management/site", "system-management/site/index", "SiteMgmt", "ri:map-pin-line", "站点管理"),
                        child("/system-management/warehouse", "system-management/warehouse/index", "WarehouseMgmt", "ri:building-2-line", "仓库管理")
                ))
        ));
    }

    private Map<String, Object> route(String path, String icon, String title, int rank, List<Map<String, Object>> children) {
        return Map.of(
                "path", path,
                "meta", Map.of("icon", icon, "title", title, "rank", rank),
                "children", children
        );
    }

    private Map<String, Object> child(String path, String component, String name, String icon, String title) {
        return Map.of(
                "path", path,
                "component", component,
                "name", name,
                "meta", Map.of("icon", icon, "title", title, "roles", List.of("admin", "common", "driver"))
        );
    }
}
