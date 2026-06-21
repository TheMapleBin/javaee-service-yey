package com.yey.tms.user.controller;

import com.yey.tms.common.ApiResponse;
import com.yey.tms.common.PageResult;
import com.yey.tms.user.pojo.dto.RoleQueryDTO;
import com.yey.tms.user.pojo.vo.RoleVO;
import com.yey.tms.user.service.RoleService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author yey
 * @since 2026-05-14
 */
@RestController
@Tag(name = "Role APIs")
public class RoleController {
    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @GetMapping({"/v1/role/list-all", "/user-role-list"})
    public ApiResponse<List<RoleVO>> listAll() {
        return ApiResponse.ok(roleService.listAll());
    }

    @PostMapping({"/v1/role/page", "/role-list"})
    public ApiResponse<PageResult<RoleVO>> page(@RequestBody RoleQueryDTO dto) {
        return ApiResponse.ok(roleService.page(dto));
    }
}