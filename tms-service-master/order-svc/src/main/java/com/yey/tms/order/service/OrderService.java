package com.yey.tms.order.service;

import com.mybatisflex.core.service.IService;
import com.yey.tms.common.PageResult;
import com.yey.tms.order.entity.Order;
import com.yey.tms.order.pojo.dto.DriverWaybillActionDTO;
import com.yey.tms.order.pojo.dto.DriverWaybillQueryDTO;
import com.yey.tms.order.pojo.dto.DriverWaybillReceiveDTO;
import com.yey.tms.order.pojo.dto.MaterialPageDTO;
import com.yey.tms.order.pojo.dto.OrderDetailDTO;
import com.yey.tms.order.pojo.dto.OrderPageDTO;
import com.yey.tms.order.pojo.dto.OrderSyncDTO;
import com.yey.tms.order.pojo.vo.DriverWaybillVO;
import com.yey.tms.order.pojo.vo.MaterialVO;
import com.yey.tms.order.pojo.vo.OrderDetailVO;
import com.yey.tms.order.pojo.vo.OrderVO;

import java.util.Map;

/**
 * @author yey
 * @since 2026-04-02
 */
public interface OrderService extends IService<Order> {
    void sync(OrderSyncDTO dto);

    PageResult<Order> page(OrderPageDTO dto);

    Map<String, Object> detail(OrderDetailDTO dto);

    PageResult<MaterialVO> materialPage(MaterialPageDTO dto);

    PageResult<DriverWaybillVO> driverWaybillPage(DriverWaybillQueryDTO dto);

    Map<String, Object> receiveDriverOrder(DriverWaybillReceiveDTO dto);

    Map<String, Object> submitDriverAction(DriverWaybillActionDTO dto);

    PageResult<OrderVO> queryPage(OrderPageDTO query);

    OrderDetailVO getDetail(Integer id);
}