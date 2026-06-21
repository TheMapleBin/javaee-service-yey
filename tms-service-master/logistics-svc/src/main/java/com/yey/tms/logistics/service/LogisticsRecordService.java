package com.yey.tms.logistics.service;

import com.yey.tms.common.PageQuery;
import com.yey.tms.common.PageResult;
import com.yey.tms.logistics.entity.LogisticsRecord;

/**
 * @author yey
 * @since 2026-05-14
 */
public interface LogisticsRecordService {
    PageResult<LogisticsRecord> page(PageQuery query);

    LogisticsRecord getById(Integer id);

    void accept(Integer orderId, Integer driverId);

    void pickup(Integer id, String location);

    void deliver(Integer id, String location, String remark);
}
