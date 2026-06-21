package com.yey.tms.user.service.impl;

import com.yey.tms.common.IdsRequest;
import com.yey.tms.common.PageResult;
import com.yey.tms.user.entity.SiteRef;
import com.yey.tms.user.entity.SiteStaff;
import com.yey.tms.user.entity.User;
import com.yey.tms.user.entity.WarehouseRef;
import com.yey.tms.user.entity.WarehouseStaff;
import com.yey.tms.user.mapper.SiteRefMapper;
import com.yey.tms.user.mapper.SiteStaffMapper;
import com.yey.tms.user.mapper.WarehouseRefMapper;
import com.yey.tms.user.mapper.WarehouseStaffMapper;
import com.yey.tms.user.pojo.dto.StaffDTO;
import com.yey.tms.user.pojo.dto.StaffPageDTO;
import com.yey.tms.user.pojo.vo.StaffVO;
import com.yey.tms.user.service.StaffService;
import com.yey.tms.user.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * @author yey
 * @since 2026-05-14
 */
@Service
public class StaffServiceImpl implements StaffService {
    private final SiteStaffMapper siteStaffMapper;
    private final WarehouseStaffMapper warehouseStaffMapper;
    private final SiteRefMapper siteRefMapper;
    private final WarehouseRefMapper warehouseRefMapper;
    private final UserService userService;

    public StaffServiceImpl(SiteStaffMapper siteStaffMapper,
                            WarehouseStaffMapper warehouseStaffMapper,
                            SiteRefMapper siteRefMapper,
                            WarehouseRefMapper warehouseRefMapper,
                            UserService userService) {
        this.siteStaffMapper = siteStaffMapper;
        this.warehouseStaffMapper = warehouseStaffMapper;
        this.siteRefMapper = siteRefMapper;
        this.warehouseRefMapper = warehouseRefMapper;
        this.userService = userService;
    }

    @Override
    public PageResult<StaffVO> stationPage(StaffPageDTO dto) {
        List<StaffVO> filtered = siteStaffMapper.selectAll().stream()
                .map(this::stationVO)
                .filter(staff -> contains(staff.getName(), dto.getName()))
                .filter(staff -> contains(staff.getPhone(), dto.getPhone()))
                .filter(staff -> contains(staff.getStationName(), dto.getStationName()))
                .filter(staff -> keyword(staff, dto.getKeyword()))
                .toList();
        return page(filtered, dto.safePageNumber(), dto.safePageSize());
    }

    @Override
    @Transactional
    public void addStation(StaffDTO dto) {
        requireUser(dto.getUserId());
        SiteStaff staff = SiteStaff.builder().userId(dto.getUserId()).siteId(dto.getStationId()).build();
        siteStaffMapper.insert(staff);
        updateUser(dto);
    }

    @Override
    @Transactional
    public void updateStation(StaffDTO dto) {
        if (dto.getId() == null) {
            throw new IllegalArgumentException("站点员工ID不能为空");
        }
        SiteStaff staff = siteStaffMapper.selectOneById(dto.getId());
        if (staff == null) {
            throw new IllegalArgumentException("站点员工不存在");
        }
        staff.setUserId(dto.getUserId());
        staff.setSiteId(dto.getStationId());
        siteStaffMapper.update(staff);
        updateUser(dto);
    }

    @Override
    public void deleteStation(IdsRequest request) {
        deleteSiteStaff(request.normalizedIds());
    }

    @Override
    public PageResult<StaffVO> warehousePage(StaffPageDTO dto) {
        List<StaffVO> filtered = warehouseStaffMapper.selectAll().stream()
                .map(this::warehouseVO)
                .filter(staff -> contains(staff.getName(), dto.getName()))
                .filter(staff -> contains(staff.getPhone(), dto.getPhone()))
                .filter(staff -> contains(staff.getWarehouseName(), dto.getWarehouseName()))
                .filter(staff -> keyword(staff, dto.getKeyword()))
                .toList();
        return page(filtered, dto.safePageNumber(), dto.safePageSize());
    }

    @Override
    @Transactional
    public void addWarehouse(StaffDTO dto) {
        requireUser(dto.getUserId());
        WarehouseStaff staff = WarehouseStaff.builder().userId(dto.getUserId()).warehouseId(dto.getWarehouseId()).build();
        warehouseStaffMapper.insert(staff);
        updateUser(dto);
    }

    @Override
    @Transactional
    public void updateWarehouse(StaffDTO dto) {
        if (dto.getId() == null) {
            throw new IllegalArgumentException("仓管员ID不能为空");
        }
        WarehouseStaff staff = warehouseStaffMapper.selectOneById(dto.getId());
        if (staff == null) {
            throw new IllegalArgumentException("仓管员不存在");
        }
        staff.setUserId(dto.getUserId());
        staff.setWarehouseId(dto.getWarehouseId());
        warehouseStaffMapper.update(staff);
        updateUser(dto);
    }

    @Override
    public void deleteWarehouse(IdsRequest request) {
        List<Integer> ids = request.normalizedIds();
        if (CollectionUtils.isEmpty(ids)) {
            throw new IllegalArgumentException("请选择要删除的仓管员");
        }
        ids.forEach(warehouseStaffMapper::deleteById);
    }

    private void deleteSiteStaff(List<Integer> ids) {
        if (CollectionUtils.isEmpty(ids)) {
            throw new IllegalArgumentException("请选择要删除的站点员工");
        }
        ids.forEach(siteStaffMapper::deleteById);
    }

    private StaffVO stationVO(SiteStaff staff) {
        StaffVO vo = baseVO(staff.getId(), staff.getUserId(), staff.getCreateTime());
        vo.setStationId(staff.getSiteId());
        SiteRef site = staff.getSiteId() == null ? null : siteRefMapper.selectOneById(staff.getSiteId());
        if (site != null) {
            vo.setStationName(site.getSiteName());
        }
        return vo;
    }

    private StaffVO warehouseVO(WarehouseStaff staff) {
        StaffVO vo = baseVO(staff.getId(), staff.getUserId(), staff.getCreateTime());
        vo.setWarehouseId(staff.getWarehouseId());
        WarehouseRef warehouse = staff.getWarehouseId() == null ? null : warehouseRefMapper.selectOneById(staff.getWarehouseId());
        if (warehouse != null) {
            vo.setWarehouseName(warehouse.getWarehouseName());
        }
        return vo;
    }

    private StaffVO baseVO(Integer id, Integer userId, java.time.LocalDateTime createTime) {
        StaffVO vo = new StaffVO();
        vo.setId(id);
        vo.setUserId(userId);
        vo.setCreateTime(createTime);
        vo.setStatus(1);
        User user = userId == null ? null : userService.getById(userId);
        if (user != null) {
            vo.setName(user.getUsername());
            vo.setPhone(user.getTel());
        }
        return vo;
    }

    private void requireUser(Integer userId) {
        if (userId == null || userService.getById(userId) == null) {
            throw new IllegalArgumentException("关联用户不存在");
        }
    }

    private void updateUser(StaffDTO dto) {
        if (dto.getUserId() == null) {
            return;
        }
        User user = userService.getById(dto.getUserId());
        if (user == null) {
            return;
        }
        if (StringUtils.hasText(dto.getName())) {
            user.setUsername(dto.getName().trim());
        }
        if (StringUtils.hasText(dto.getPhone())) {
            user.setTel(dto.getPhone().trim());
        }
        userService.updateById(user);
    }

    private boolean keyword(StaffVO staff, String keyword) {
        return !StringUtils.hasText(keyword)
                || contains(staff.getName(), keyword)
                || contains(staff.getPhone(), keyword)
                || contains(staff.getStationName(), keyword)
                || contains(staff.getWarehouseName(), keyword);
    }

    private boolean contains(String source, String keyword) {
        return !StringUtils.hasText(keyword) || (source != null && source.contains(keyword));
    }

    private PageResult<StaffVO> page(List<StaffVO> list, int pageNumber, int pageSize) {
        int from = Math.min((pageNumber - 1) * pageSize, list.size());
        int to = Math.min(from + pageSize, list.size());
        return PageResult.of(list.subList(from, to), list.size(), pageSize, pageNumber);
    }
}