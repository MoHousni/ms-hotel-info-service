package com.hotel.info.infrastructure.mapper;

import com.hotel.info.domain.model.entity.Hotel;
import com.hotel.info.infrastructure.dto.ExternalHotelDto;
import com.hotel.info.infrastructure.persistence.r2dbc.entity.HotelEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {AddressMapper.class, CheckinMapper.class})
public interface HotelMapper {

  @Mapping(source = "hotelId", target = "hotelId")
  Hotel toHotel(HotelEntity hotelEntity);

  @Mapping(source = "hotelId", target = "hotelId")
  HotelEntity toHotelEntity(Hotel hotel);

  @Mapping(source = "hotelId", target = "hotelId")
  @Mapping(source = "cupidId", target = "cupidId")
  Hotel toHotel(ExternalHotelDto externalHotelDto);
}