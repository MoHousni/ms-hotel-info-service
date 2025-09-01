package com.hotel.info.infrastructure.mapper;

import com.hotel.info.domain.model.entity.Hotel;
import com.hotel.info.infrastructure.dto.ExternalHotelDto;
import com.hotel.info.infrastructure.persistence.r2dbc.entity.HotelEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface HotelMapper {
  Hotel toHotel(HotelEntity hotelEntity);
  HotelEntity toHotelEntity(Hotel hotel);

  Hotel toHotel(ExternalHotelDto externalHotelDto);
}
