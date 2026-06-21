package com.yey.tms.user.service;

import com.mybatisflex.core.service.IService;
import com.yey.tms.user.entity.UserRole;
import com.yey.tms.user.pojo.dto.RoleBindingDTO;

import java.util.List;

/**
 * @author yey
 * @since 2026-03-19
 */
public interface UserRoleService extends IService<UserRole> {
    void bind(RoleBindingDTO dto);

    List<Integer> idsByUserId(Integer userId);

    Integer firstRoleIdByUserId(Integer userId);

    void deleteByUserIds(List<Integer> userIds);
}