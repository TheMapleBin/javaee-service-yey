package com.yey.tms.user.service;

import com.yey.tms.common.IdsRequest;
import com.yey.tms.common.PageResult;
import com.yey.tms.user.pojo.dto.StaffDTO;
import com.yey.tms.user.pojo.dto.StaffPageDTO;
import com.yey.tms.user.pojo.vo.StaffVO;

/**
 * @author yey
 * @since 2026-05-14
 */
public interface StaffService {
    PageResult<StaffVO> stationPage(StaffPageDTO dto);

    void addStation(StaffDTO dto);

    void updateStation(StaffDTO dto);

    void deleteStation(IdsRequest request);

    PageResult<StaffVO> warehousePage(StaffPageDTO dto);

    void addWarehouse(StaffDTO dto);

    void updateWarehouse(StaffDTO dto);

    void deleteWarehouse(IdsRequest request);
}