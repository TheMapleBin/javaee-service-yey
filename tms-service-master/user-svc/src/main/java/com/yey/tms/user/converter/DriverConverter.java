package com.yey.tms.user.converter;

import com.yey.tms.user.entity.Driver;
import com.yey.tms.user.pojo.dto.AddDriverDTO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * @author yey
 * @since 2026-04-03
 */
@Mapper
public interface DriverConverter {
    DriverConverter INSTANCE = Mappers.getMapper(DriverConverter.class);

    Driver fromDTO(AddDriverDTO dto);
}

