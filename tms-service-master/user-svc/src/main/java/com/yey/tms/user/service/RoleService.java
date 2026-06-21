package com.yey.tms.user.service;

import com.mybatisflex.core.service.IService;
import com.yey.tms.common.PageResult;
import com.yey.tms.user.entity.Role;
import com.yey.tms.user.pojo.dto.RoleQueryDTO;
import com.yey.tms.user.pojo.vo.RoleVO;

import java.util.List;

/**
 * @author yey
 * @since 2026-05-14
 */
public interface RoleService extends IService<Role> {
    List<RoleVO> listAll();

    PageResult<RoleVO> page(RoleQueryDTO dto);

    String nameById(Integer id);
}