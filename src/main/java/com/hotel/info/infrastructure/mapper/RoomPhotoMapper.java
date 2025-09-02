package com.hotel.info.infrastructure.mapper;

import com.hotel.info.domain.model.entity.RoomPhoto;
import com.hotel.info.infrastructure.persistence.r2dbc.entity.RoomPhotoEntity;
import java.util.Set;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoomPhotoMapper {
  RoomPhoto toModel(RoomPhotoEntity roomPhotoEntity);
  RoomPhotoEntity toEntity(RoomPhoto roomPhoto);
  Set<RoomPhotoEntity> toEntitiesSet(Set<RoomPhoto> roomPhotos);
  Set<RoomPhoto> toModelSet(Set<RoomPhotoEntity> roomPhotoEntities);
}
