package com.yey.tms.user.controller;

import com.yey.tms.common.ApiResponse;
import com.yey.tms.common.IdsRequest;
import com.yey.tms.common.PageResult;
import com.yey.tms.user.pojo.dto.RoleBindingDTO;
import com.yey.tms.user.pojo.dto.UniqueCheckDTO;
import com.yey.tms.user.pojo.dto.UserBindingDTO;
import com.yey.tms.user.pojo.dto.UserQueryDTO;
import com.yey.tms.user.pojo.dto.UserRegisterDTO;
import com.yey.tms.user.pojo.dto.UserSaveDTO;
import com.yey.tms.user.pojo.vo.UserVO;
import com.yey.tms.user.service.UserRoleService;
import com.yey.tms.user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * @author yey
 * @since 2026-04-04
 */
@RestController
@Validated
@Tag(name = "User APIs")
public class UserController {
    private final UserService userService;
    private final UserRoleService userRoleService;

    public UserController(UserService userService, UserRoleService userRoleService) {
        this.userService = userService;
        this.userRoleService = userRoleService;
    }

    @GetMapping("/v1/user/page")
    @Operation(summary = "Query user page")
    public ApiResponse<PageResult<UserVO>> page(UserQueryDTO dto) {
        return ApiResponse.ok(userService.page(dto));
    }

    @PostMapping({"/v1/user/page", "/user-management-list"})
    @Operation(summary = "Query user page")
    public ApiResponse<PageResult<UserVO>> pageByBody(@RequestBody UserQueryDTO dto) {
        return ApiResponse.ok(userService.page(dto));
    }

    @PostMapping("/v1/user/register")
    @Operation(summary = "Register user")
    public ApiResponse<Integer> register(@Valid @RequestBody UserRegisterDTO dto) {
        return ApiResponse.ok(userService.register(dto));
    }

    @PostMapping({"/v1/user/add", "/user-management-add"})
    @Operation(summary = "Add user")
    public ApiResponse<Integer> add(@RequestBody UserSaveDTO dto) {
        return ApiResponse.ok(userService.add(dto));
    }

    @PostMapping({"/v1/user/update", "/user-management-update"})
    @Operation(summary = "Update user")
    public ApiResponse<Void> update(@RequestBody UserSaveDTO dto) {
        userService.update(dto);
        return ApiResponse.ok();
    }

    @PostMapping({"/v1/user/delete", "/user-management-delete"})
    @Operation(summary = "Delete user")
    public ApiResponse<Void> deleteByBody(@RequestBody IdsRequest request) {
        userService.delete(request);
        return ApiResponse.ok();
    }

    @DeleteMapping("/v1/user")
    @Operation(summary = "Delete user")
    public ApiResponse<Void> delete(@RequestParam("id") Integer id) {
        IdsRequest request = new IdsRequest();
        request.setId(id);
        userService.delete(request);
        return ApiResponse.ok();
    }

    @PutMapping("/v1/user/binding")
    @Operation(summary = "Bind user phone and email")
    public ApiResponse<Void> bind(@Valid @RequestBody UserBindingDTO dto) {
        userService.bind(dto);
        return ApiResponse.ok();
    }

    @PostMapping({"/v1/user/bind-role", "/v1/user/role", "/user-bind-role"})
    @Operation(summary = "Bind user role")
    public ApiResponse<Void> bindRole(@RequestBody RoleBindingDTO dto) {
        userRoleService.bind(dto);
        return ApiResponse.ok();
    }

    @PostMapping({"/v1/user/check-phone", "/check-user-phone"})
    public ApiResponse<Map<String, Boolean>> checkPhone(@RequestBody UniqueCheckDTO dto) {
        return ApiResponse.ok(Map.of("exists", userService.phoneExists(dto)));
    }

    @PostMapping({"/v1/user/check-email", "/check-user-email"})
    public ApiResponse<Map<String, Boolean>> checkEmail(@RequestBody UniqueCheckDTO dto) {
        return ApiResponse.ok(Map.of("exists", userService.emailExists(dto)));
    }
}