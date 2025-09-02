package com.hotel.info.infrastructure.mapper;

import com.hotel.info.domain.model.entity.HotelFacility;
import com.hotel.info.infrastructure.persistence.r2dbc.entity.HotelFacilityEntity;
import java.util.Set;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface HotelFacilityMapper {
  HotelFacility toModel(HotelFacilityEntity hotelFacilityEntity);
  HotelFacilityEntity toEntity(HotelFacility hotelFacility);
  Set<HotelFacilityEntity> toEntitiesSet(Set<HotelFacility> hotelFacilities);
  Set<HotelFacility> toModelSet(Set<HotelFacilityEntity> hotelFacilityEntities);
}
