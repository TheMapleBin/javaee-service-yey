package com.yey.tms.user.controller;

import com.yey.tms.common.ApiResponse;
import com.yey.tms.common.PageResult;
import com.yey.tms.user.pojo.dto.RoleQueryDTO;
import com.yey.tms.user.pojo.dto.UserQueryDTO;
import com.yey.tms.user.pojo.vo.RoleVO;
import com.yey.tms.user.pojo.vo.UserVO;
import com.yey.tms.user.service.RoleService;
import com.yey.tms.user.service.UserRoleService;
import com.yey.tms.user.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * @author yey
 * @since 2026-05-14
 */
@RestController
public class FrontendCompatibilityController {
    private final UserService userService;
    private final RoleService roleService;
    private final UserRoleService userRoleService;

    public FrontendCompatibilityController(UserService userService, RoleService roleService, UserRoleService userRoleService) {
        this.userService = userService;
        this.roleService = roleService;
        this.userRoleService = userRoleService;
    }

    @PostMapping("/user")
    public ApiResponse<PageResult<UserVO>> user(@RequestBody(required = false) Map<String, Object> body) {
        UserQueryDTO dto = new UserQueryDTO();
        dto.setUsername(text(body, "username"));
        dto.setPhone(text(body, "phone"));
        dto.setTel(text(body, "tel"));
        dto.setEmail(text(body, "email"));
        dto.setKeyword(text(body, "keyword"));
        dto.setStatus(integer(body, "status"));
        fillPage(dto, body);
        return ApiResponse.ok(userService.page(dto));
    }

    @GetMapping("/list-all-role")
    public ApiResponse<List<RoleVO>> listAllRole() {
        return ApiResponse.ok(roleService.listAll());
    }

    @PostMapping("/list-role-ids")
    public ApiResponse<List<Integer>> listRoleIds(@RequestBody(required = false) Map<String, Object> body) {
        Integer userId = firstInteger(body, "userId", "id");
        return ApiResponse.ok(userRoleService.idsByUserId(userId));
    }

    @PostMapping("/role")
    public ApiResponse<PageResult<RoleVO>> role(@RequestBody(required = false) Map<String, Object> body) {
        RoleQueryDTO dto = new RoleQueryDTO();
        dto.setName(text(body, "name"));
        dto.setCode(text(body, "code"));
        fillPage(dto, body);
        return ApiResponse.ok(roleService.page(dto));
    }

    @PostMapping("/menu")
    public ApiResponse<List<Map<String, Object>>> menu() {
        return ApiResponse.ok(List.of(
                Map.of("id", 1, "name", "用户管理", "path", "/user-management"),
                Map.of("id", 2, "name", "订单管理", "path", "/order-management"),
                Map.of("id", 3, "name", "系统管理", "path", "/system-management")
        ));
    }

    @PostMapping("/dept")
    public ApiResponse<List<Map<String, Object>>> dept() {
        return ApiResponse.ok(List.of(
                Map.of("id", 1, "name", "运输部"),
                Map.of("id", 2, "name", "仓储部")
        ));
    }

    @PostMapping({"/online-logs", "/login-logs", "/operation-logs", "/system-logs"})
    public ApiResponse<PageResult<Map<String, Object>>> emptyLogPage(@RequestBody(required = false) Map<String, Object> body) {
        int pageSize = integerOrDefault(body, "pageSize", 10);
        int pageNumber = integerOrDefault(body, "pageNumber", 1);
        return ApiResponse.ok(PageResult.of(List.of(), 0, pageSize, pageNumber));
    }

    @PostMapping("/system-logs-detail")
    public ApiResponse<Map<String, Object>> systemLogDetail(@RequestBody(required = false) Map<String, Object> body) {
        return ApiResponse.ok(Map.of(
                "id", firstInteger(body, "id", "logId"),
                "content", "",
                "source", "yey-tms-service"
        ));
    }

    @PostMapping("/role-menu")
    public ApiResponse<List<Map<String, Object>>> roleMenu() {
        return menu();
    }

    @PostMapping("/role-menu-ids")
    public ApiResponse<List<Integer>> roleMenuIds() {
        return ApiResponse.ok(List.of(1, 2, 3));
    }

    private void fillPage(com.yey.tms.common.PageQuery dto, Map<String, Object> body) {
        dto.setPageSize(integerOrDefault(body, "pageSize", dto.getPageSize()));
        dto.setPageNumber(integerOrDefault(body, "pageNumber", dto.getPageNumber()));
    }

    private String text(Map<String, Object> body, String key) {
        if (body == null || body.get(key) == null) {
            return null;
        }
        String value = String.valueOf(body.get(key)).trim();
        return value.isEmpty() ? null : value;
    }

    private Integer firstInteger(Map<String, Object> body, String first, String second) {
        Integer value = integer(body, first);
        return value == null ? integer(body, second) : value;
    }

    private Integer integer(Map<String, Object> body, String key) {
        if (body == null || body.get(key) == null) {
            return null;
        }
        Object value = body.get(key);
        if (value instanceof Number number) {
            return number.intValue();
        }
        try {
            return Integer.valueOf(String.valueOf(value));
        } catch (NumberFormatException ignored) {
            return null;
        }
    }

    private int integerOrDefault(Map<String, Object> body, String key, int defaultValue) {
        Integer value = integer(body, key);
        return value == null || value <= 0 ? defaultValue : value;
    }
}
