package com.yey.tms.order.converter;

import com.yey.tms.order.entity.Order;
import com.yey.tms.order.pojo.dto.OrderSyncDTO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * @author yey
 * @since 2026-04-02
 */
@Mapper
public interface OrderConverter {
    OrderConverter INSTANCE = Mappers.getMapper(OrderConverter.class);

    Order fromSyncDTO(OrderSyncDTO dto);
}

