package com.yey.tms.user.service;

import com.mybatisflex.core.service.IService;
import com.yey.tms.common.IdsRequest;
import com.yey.tms.common.PageResult;
import com.yey.tms.user.entity.Driver;
import com.yey.tms.user.pojo.dto.AddDriverDTO;
import com.yey.tms.user.pojo.dto.DriverPageDTO;
import com.yey.tms.user.pojo.vo.DriverVO;

/**
 * @author yey
 * @since 2026-04-03
 */
public interface DriverService extends IService<Driver> {
    Integer add(AddDriverDTO dto);

    void update(AddDriverDTO dto);

    void delete(IdsRequest request);

    PageResult<DriverVO> page(DriverPageDTO dto);
}