package com.yey.tms.user.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yey.tms.common.IdsRequest;
import com.yey.tms.common.PageResult;
import com.yey.tms.user.entity.User;
import com.yey.tms.user.mapper.UserMapper;
import com.yey.tms.user.pojo.dto.RoleBindingDTO;
import com.yey.tms.user.pojo.dto.UniqueCheckDTO;
import com.yey.tms.user.pojo.dto.UserBindingDTO;
import com.yey.tms.user.pojo.dto.UserQueryDTO;
import com.yey.tms.user.pojo.dto.UserRegisterDTO;
import com.yey.tms.user.pojo.dto.UserSaveDTO;
import com.yey.tms.user.pojo.vo.UserVO;
import com.yey.tms.user.service.RoleService;
import com.yey.tms.user.service.UserRoleService;
import com.yey.tms.user.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.List;

import static com.yey.tms.user.entity.table.UserTableDef.USER;

/**
 * @author yey
 * @since 2026-03-05
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    private final PasswordEncoder passwordEncoder;
    private final UserRoleService userRoleService;
    private final RoleService roleService;

    public UserServiceImpl(PasswordEncoder passwordEncoder, UserRoleService userRoleService, RoleService roleService) {
        this.passwordEncoder = passwordEncoder;
        this.userRoleService = userRoleService;
        this.roleService = roleService;
    }

    @Override
    public PageResult<UserVO> page(UserQueryDTO dto) {
        UserQueryDTO query = dto == null ? new UserQueryDTO() : dto;
        List<UserVO> filtered = list().stream()
                .map(this::toVO)
                .filter(user -> contains(user.getUsername(), query.getUsername()))
                .filter(user -> contains(user.getPhone(), firstText(query.getPhone(), query.getTel())))
                .filter(user -> contains(user.getEmail(), query.getEmail()))
                .filter(user -> query.getStatus() == null || query.getStatus().equals(user.getStatus()))
                .filter(user -> keyword(user, query.getKeyword()))
                .toList();
        return page(filtered, query.safePageNumber(), query.safePageSize());
    }

    @Override
    public Integer register(UserRegisterDTO dto) {
        if (dto == null || !StringUtils.hasText(dto.getUsername()) || !StringUtils.hasText(dto.getPassword())) {
            throw new IllegalArgumentException("Username and password must not be blank");
        }
        UserSaveDTO saveDTO = new UserSaveDTO();
        saveDTO.setUsername(dto.getUsername());
        saveDTO.setPassword(dto.getPassword());
        return add(saveDTO);
    }

    @Override
    @Transactional
    public Integer add(UserSaveDTO dto) {
        if (dto == null || !StringUtils.hasText(dto.getUsername())) {
            throw new IllegalArgumentException("Username must not be blank");
        }
        String username = dto.getUsername().trim();
        if (findByUsername(username) != null) {
            throw new IllegalArgumentException("Username already exists");
        }
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(StringUtils.hasText(dto.getPassword()) ? dto.getPassword() : "123456"));
        user.setTel(trimToNull(dto.effectiveTel()));
        user.setEmail(trimToNull(dto.getEmail()));
        save(user);
        bindRoleIfPresent(user.getId(), dto.getRoleId());
        return user.getId();
    }

    @Override
    @Transactional
    public void update(UserSaveDTO dto) {
        if (dto == null || dto.getId() == null) {
            throw new IllegalArgumentException("User id must not be null");
        }
        User user = getById(dto.getId());
        if (user == null) {
            throw new IllegalArgumentException("User does not exist");
        }
        if (StringUtils.hasText(dto.getUsername())) {
            user.setUsername(dto.getUsername().trim());
        }
        if (StringUtils.hasText(dto.getPassword())) {
            user.setPassword(passwordEncoder.encode(dto.getPassword()));
        }
        user.setTel(trimToNull(dto.effectiveTel()));
        user.setEmail(trimToNull(dto.getEmail()));
        updateById(user);
        bindRoleIfPresent(user.getId(), dto.getRoleId());
    }

    @Override
    @Transactional
    public void delete(IdsRequest request) {
        List<Integer> ids = request == null ? List.of() : request.normalizedIds();
        if (CollectionUtils.isEmpty(ids)) {
            throw new IllegalArgumentException("Please select users to delete");
        }
        ids.forEach(this::removeById);
        userRoleService.deleteByUserIds(ids);
    }

    @Override
    public void bind(UserBindingDTO dto) {
        if (dto == null || dto.getId() == null) {
            throw new IllegalArgumentException("User id must not be null");
        }
        User user = getById(dto.getId());
        if (user == null) {
            throw new IllegalArgumentException("User does not exist");
        }
        user.setTel(trimToNull(dto.effectiveTel()));
        user.setEmail(trimToNull(dto.getEmail()));
        updateById(user);
    }

    @Override
    public boolean phoneExists(UniqueCheckDTO dto) {
        String tel = dto == null ? null : trimToNull(dto.effectiveTel());
        if (tel == null) {
            return false;
        }
        return list().stream()
                .anyMatch(user -> tel.equals(user.getTel()) && !sameId(user.getId(), dto.getExcludeId()));
    }

    @Override
    public boolean emailExists(UniqueCheckDTO dto) {
        String email = dto == null ? null : trimToNull(dto.getEmail());
        if (email == null) {
            return false;
        }
        return list().stream()
                .anyMatch(user -> email.equals(user.getEmail()) && !sameId(user.getId(), dto.getExcludeId()));
    }

    @Override
    public User findByUsername(String username) {
        if (!StringUtils.hasText(username)) {
            return null;
        }
        return getOne(QueryWrapper.create().where(USER.USERNAME.eq(username.trim())));
    }

    @Override
    public UserVO toVO(User user) {
        UserVO vo = new UserVO();
        vo.setId(user.getId());
        vo.setUsername(user.getUsername());
        vo.setPhone(user.getTel());
        vo.setTel(user.getTel());
        vo.setEmail(user.getEmail());
        Integer roleId = userRoleService.firstRoleIdByUserId(user.getId());
        vo.setRoleId(roleId);
        vo.setRole(roleService.nameById(roleId));
        vo.setStatus(Boolean.TRUE.equals(user.getIsDelete()) ? 0 : 1);
        vo.setCreateTime(user.getCreateTime());
        return vo;
    }

    private void bindRoleIfPresent(Integer userId, Integer roleId) {
        if (roleId == null) {
            return;
        }
        RoleBindingDTO dto = new RoleBindingDTO();
        dto.setUserId(userId);
        dto.setRoleId(roleId);
        userRoleService.bind(dto);
    }

    private PageResult<UserVO> page(List<UserVO> list, int pageNumber, int pageSize) {
        int from = Math.min((pageNumber - 1) * pageSize, list.size());
        int to = Math.min(from + pageSize, list.size());
        return PageResult.of(list.subList(from, to), list.size(), pageSize, pageNumber);
    }

    private boolean keyword(UserVO user, String keyword) {
        return !StringUtils.hasText(keyword)
                || contains(user.getUsername(), keyword)
                || contains(user.getPhone(), keyword)
                || contains(user.getEmail(), keyword);
    }

    private boolean contains(String source, String keyword) {
        return !StringUtils.hasText(keyword) || (source != null && source.contains(keyword));
    }

    private boolean sameId(Integer left, Integer right) {
        return left != null && left.equals(right);
    }

    private String trimToNull(String value) {
        return StringUtils.hasText(value) ? value.trim() : null;
    }

    private String firstText(String left, String right) {
        return StringUtils.hasText(left) ? left : right;
    }
}
