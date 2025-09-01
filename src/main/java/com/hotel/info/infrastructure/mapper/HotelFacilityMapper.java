package com.hotel.info.infrastructure.mapper;

import com.hotel.info.domain.model.entity.HotelFacility;
import com.hotel.info.infrastructure.persistence.r2dbc.entity.HotelFacilityEntity;
import java.util.Set;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface HotelFacilityMapper {
  HotelFacility toModel(HotelFacilityEntity hotelPhotoEntity);
  HotelFacilityEntity toEntity(HotelFacility hotelPhoto);
  Set<HotelFacilityEntity> toEntitiesSet(Set<HotelFacility> hotelPhotos);
  Set<HotelFacility> toModelSet(Set<HotelFacilityEntity> hotelPhotoEntities);
}
