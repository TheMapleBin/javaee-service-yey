package com.yey.tms.logistics.service.impl;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.yey.tms.common.PageQuery;
import com.yey.tms.common.PageResult;
import com.yey.tms.logistics.entity.LogisticsRecord;
import com.yey.tms.logistics.enums.LogisticsAction;
import com.yey.tms.logistics.mapper.LogisticsRecordMapper;
import com.yey.tms.logistics.service.LogisticsRecordService;
import org.springframework.stereotype.Service;

/**
 * @author yey
 * @since 2026-05-14
 */
@Service
public class LogisticsRecordServiceImpl implements LogisticsRecordService {
    private final LogisticsRecordMapper logisticsRecordMapper;

    public LogisticsRecordServiceImpl(LogisticsRecordMapper logisticsRecordMapper) {
        this.logisticsRecordMapper = logisticsRecordMapper;
    }

    @Override
    public PageResult<LogisticsRecord> page(PageQuery query) {
        Page<LogisticsRecord> page = logisticsRecordMapper.paginate(
                Page.of(query.safePageNumber(), query.safePageSize()),
                QueryWrapper.create().orderBy("create_time", false)
        );
        return PageResult.of(page.getRecords(), page.getTotalRow(), page.getPageSize(), page.getPageNumber());
    }

    @Override
    public LogisticsRecord getById(Integer id) {
        return logisticsRecordMapper.selectOneById(id);
    }

    @Override
    public void accept(Integer orderId, Integer driverId) {
        LogisticsRecord record = new LogisticsRecord();
        record.setOrderId(orderId);
        record.setDriverId(driverId);
        record.setAction(LogisticsAction.ACCEPT.getDesc());
        record.setStatus(LogisticsAction.ACCEPT.getStep());
        logisticsRecordMapper.insert(record);
    }

    @Override
    public void pickup(Integer id, String location) {
        LogisticsRecord record = logisticsRecordMapper.selectOneById(id);
        if (record != null) {
            record.setAction(LogisticsAction.PICKUP.getDesc());
            record.setLocation(location);
            record.setStatus(LogisticsAction.PICKUP.getStep());
            logisticsRecordMapper.update(record);
        }
    }

    @Override
    public void deliver(Integer id, String location, String remark) {
        LogisticsRecord record = logisticsRecordMapper.selectOneById(id);
        if (record != null) {
            record.setAction(LogisticsAction.DELIVER.getDesc());
            record.setLocation(location);
            record.setRemark(remark);
            record.setStatus(LogisticsAction.DELIVER.getStep());
            logisticsRecordMapper.update(record);
        }
    }
}
