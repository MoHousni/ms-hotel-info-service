package com.hotel.info.infrastructure.mapper;

import com.hotel.info.domain.model.entity.HotelPhoto;
import com.hotel.info.infrastructure.persistence.r2dbc.entity.HotelPhotoEntity;
import java.util.Set;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface HotelPhotoMapper {
  HotelPhoto toModel(HotelPhotoEntity hotelPhotoEntity);

  @Mapping(target = "hotel", ignore = true)
  HotelPhotoEntity toEntity(HotelPhoto hotelPhoto);
  Set<HotelPhotoEntity> toEntitiesSet(Set<HotelPhoto> hotelPhotos);
  Set<HotelPhoto> toModelSet(Set<HotelPhotoEntity> hotelPhotoEntities);
}
