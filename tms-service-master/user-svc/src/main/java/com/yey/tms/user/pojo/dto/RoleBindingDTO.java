package com.yey.tms.user.pojo.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * @author yey
 * @since 2026-04-03
 */
@Data
public class RoleBindingDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260403L;

    private Integer userId;
    private Integer roleId;
    private List<Integer> roleIds;

    public List<Integer> normalizedRoleIds() {
        if (roleIds != null && !roleIds.isEmpty()) {
            return roleIds;
        }
        List<Integer> result = new ArrayList<>();
        if (roleId != null) {
            result.add(roleId);
        }
        return result;
    }
}