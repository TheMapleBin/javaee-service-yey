package com.yey.tms.user.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yey.tms.common.IdsRequest;
import com.yey.tms.common.PageResult;
import com.yey.tms.user.config.RoleProperties;
import com.yey.tms.user.entity.Driver;
import com.yey.tms.user.entity.User;
import com.yey.tms.user.mapper.DriverMapper;
import com.yey.tms.user.pojo.dto.AddDriverDTO;
import com.yey.tms.user.pojo.dto.DriverPageDTO;
import com.yey.tms.user.pojo.dto.RoleBindingDTO;
import com.yey.tms.user.pojo.vo.DriverVO;
import com.yey.tms.user.service.DriverService;
import com.yey.tms.user.service.UserRoleService;
import com.yey.tms.user.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * @author yey
 * @since 2026-04-03
 */
@Service
public class DriverServiceImpl extends ServiceImpl<DriverMapper, Driver> implements DriverService {
    private final UserRoleService userRoleService;
    private final UserService userService;
    private final RoleProperties roleProperties;

    public DriverServiceImpl(UserRoleService userRoleService, UserService userService, RoleProperties roleProperties) {
        this.userRoleService = userRoleService;
        this.userService = userService;
        this.roleProperties = roleProperties;
    }

    @Override
    @Transactional
    public Integer add(AddDriverDTO dto) {
        Driver driver = new Driver();
        copy(dto, driver);
        save(driver);
        bindDriverRole(dto.getUserId());
        updateUserPhone(dto);
        return driver.getId();
    }

    @Override
    @Transactional
    public void update(AddDriverDTO dto) {
        if (dto.getId() == null) {
            throw new IllegalArgumentException("司机ID不能为空");
        }
        Driver driver = getById(dto.getId());
        if (driver == null) {
            throw new IllegalArgumentException("司机不存在");
        }
        copy(dto, driver);
        updateById(driver);
        updateUserPhone(dto);
    }

    @Override
    @Transactional
    public void delete(IdsRequest request) {
        List<Integer> ids = request.normalizedIds();
        if (CollectionUtils.isEmpty(ids)) {
            throw new IllegalArgumentException("请选择要删除的司机");
        }
        ids.forEach(this::removeById);
    }

    @Override
    public PageResult<DriverVO> page(DriverPageDTO dto) {
        List<DriverVO> filtered = list().stream()
                .map(this::toVO)
                .filter(driver -> contains(driver.getName(), dto.getName()))
                .filter(driver -> contains(driver.getPhone(), dto.getPhone()))
                .filter(driver -> contains(driver.getLicenseNo(), firstText(dto.getLicenseNo(), dto.getDrivingLicense())))
                .filter(driver -> dto.getStatus() == null || dto.getStatus().equals(driver.getStatus()))
                .filter(driver -> keyword(driver, dto.getKeyword()))
                .toList();
        return page(filtered, dto.safePageNumber(), dto.safePageSize());
    }

    private void copy(AddDriverDTO dto, Driver driver) {
        if (dto.getUserId() == null) {
            throw new IllegalArgumentException("关联用户不能为空");
        }
        driver.setUserId(dto.getUserId().longValue());
        driver.setName(trimToNull(dto.getName()));
        driver.setSex(dto.getSex());
        driver.setBirthday(dto.getBirthday());
        driver.setDrivingLicense(trimToNull(dto.effectiveLicenseNo()));
        driver.setIdentificationCard(trimToNull(dto.getIdentificationCard()));
        driver.setLicensePlateNumber(trimToNull(dto.effectiveVehiclePlate()));
    }

    private void updateUserPhone(AddDriverDTO dto) {
        if (dto.getUserId() == null || !StringUtils.hasText(dto.getPhone())) {
            return;
        }
        User user = userService.getById(dto.getUserId());
        if (user == null) {
            return;
        }
        user.setTel(dto.getPhone().trim());
        userService.updateById(user);
    }

    private void bindDriverRole(Integer userId) {
        if (userId == null || roleProperties.getDriver() == null || roleProperties.getDriver().getRoleId() == null) {
            return;
        }
        RoleBindingDTO dto = new RoleBindingDTO();
        dto.setUserId(userId);
        dto.setRoleId(roleProperties.getDriver().getRoleId());
        userRoleService.bind(dto);
    }

    private DriverVO toVO(Driver driver) {
        DriverVO vo = new DriverVO();
        vo.setId(driver.getId());
        vo.setUserId(driver.getUserId());
        vo.setName(driver.getName());
        vo.setSex(driver.getSex());
        vo.setBirthday(driver.getBirthday());
        vo.setDrivingLicense(driver.getDrivingLicense());
        vo.setLicenseNo(driver.getDrivingLicense());
        vo.setIdentificationCard(driver.getIdentificationCard());
        vo.setLicensePlateNumber(driver.getLicensePlateNumber());
        vo.setVehiclePlate(driver.getLicensePlateNumber());
        vo.setStatus(Boolean.TRUE.equals(driver.getIsDelete()) ? 0 : 1);
        vo.setCreateTime(driver.getCreateTime());
        if (driver.getUserId() != null) {
            User user = userService.getById(driver.getUserId());
            if (user != null) {
                vo.setUsername(user.getUsername());
                vo.setPhone(user.getTel());
                vo.setTel(user.getTel());
                vo.setEmail(user.getEmail());
            }
        }
        return vo;
    }

    private PageResult<DriverVO> page(List<DriverVO> list, int pageNumber, int pageSize) {
        int from = Math.min((pageNumber - 1) * pageSize, list.size());
        int to = Math.min(from + pageSize, list.size());
        return PageResult.of(list.subList(from, to), list.size(), pageSize, pageNumber);
    }

    private boolean keyword(DriverVO driver, String keyword) {
        return !StringUtils.hasText(keyword)
                || contains(driver.getName(), keyword)
                || contains(driver.getPhone(), keyword)
                || contains(driver.getUsername(), keyword)
                || contains(driver.getVehiclePlate(), keyword);
    }

    private boolean contains(String source, String keyword) {
        return !StringUtils.hasText(keyword) || (source != null && source.contains(keyword));
    }

    private String trimToNull(String value) {
        return StringUtils.hasText(value) ? value.trim() : null;
    }

    private String firstText(String left, String right) {
        return StringUtils.hasText(left) ? left : right;
    }
}