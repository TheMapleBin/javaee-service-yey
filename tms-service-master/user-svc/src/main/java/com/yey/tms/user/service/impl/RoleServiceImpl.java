package com.yey.tms.user.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yey.tms.common.PageResult;
import com.yey.tms.user.entity.Role;
import com.yey.tms.user.mapper.RoleMapper;
import com.yey.tms.user.pojo.dto.RoleQueryDTO;
import com.yey.tms.user.pojo.vo.RoleVO;
import com.yey.tms.user.service.RoleService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * @author yey
 * @since 2026-05-14
 */
@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements RoleService {
    @Override
    public List<RoleVO> listAll() {
        List<RoleVO> roles = list().stream().map(this::toVO).toList();
        return roles.isEmpty() ? fallbackRoles() : roles;
    }

    @Override
    public PageResult<RoleVO> page(RoleQueryDTO dto) {
        RoleQueryDTO query = dto == null ? new RoleQueryDTO() : dto;
        List<RoleVO> filtered = listAll().stream()
                .filter(role -> contains(role.getName(), query.getName()))
                .filter(role -> contains(role.getCode(), query.getCode()))
                .toList();
        return page(filtered, query.safePageNumber(), query.safePageSize());
    }

    @Override
    public String nameById(Integer id) {
        if (id == null) {
            return null;
        }
        return listAll().stream()
                .filter(role -> id.equals(role.getId()))
                .map(RoleVO::getName)
                .findFirst()
                .orElse(null);
    }

    private RoleVO toVO(Role role) {
        RoleVO vo = new RoleVO();
        vo.setId(role.getId());
        vo.setName(role.getRoleName());
        vo.setCode(code(role));
        vo.setCreateTime(role.getCreateTime());
        return vo;
    }

    private String code(Role role) {
        if (role.getId() != null && role.getId() == 1) {
            return "admin";
        }
        if (role.getId() != null && role.getId() == 2) {
            return "driver";
        }
        if (!StringUtils.hasText(role.getRoleName())) {
            return "role" + role.getId();
        }
        return role.getRoleName().toLowerCase(Locale.ROOT).replace(" ", "-");
    }

    private List<RoleVO> fallbackRoles() {
        List<RoleVO> roles = new ArrayList<>();
        roles.add(new RoleVO(1, "管理员", "admin", null));
        roles.add(new RoleVO(2, "司机", "driver", null));
        roles.add(new RoleVO(3, "普通用户", "common", null));
        return roles;
    }

    private boolean contains(String source, String keyword) {
        return !StringUtils.hasText(keyword) || (source != null && source.contains(keyword));
    }

    private PageResult<RoleVO> page(List<RoleVO> list, int pageNumber, int pageSize) {
        int from = Math.min((pageNumber - 1) * pageSize, list.size());
        int to = Math.min(from + pageSize, list.size());
        return PageResult.of(list.subList(from, to), list.size(), pageSize, pageNumber);
    }
}
