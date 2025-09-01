package com.hotel.info.infrastructure.mapper;

import com.hotel.info.domain.model.entity.Checkin;
import com.hotel.info.infrastructure.dto.ExternalCheckinDto;
import com.hotel.info.infrastructure.persistence.r2dbc.entity.CheckinEntity;
import java.util.Set;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CheckinMapper {
  Checkin toModel(CheckinEntity hotelPhotoEntity);
  CheckinEntity toEntity(Checkin hotelPhoto);
  Set<CheckinEntity> toEntitiesSet(Set<Checkin> hotelPhotos);
  Set<Checkin> toModelSet(Set<CheckinEntity> hotelPhotoEntities);
  Checkin toModel(ExternalCheckinDto externalCheckinDto);
}
