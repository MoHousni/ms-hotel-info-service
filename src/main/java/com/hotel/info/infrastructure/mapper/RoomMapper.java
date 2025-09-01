package com.hotel.info.infrastructure.mapper;

import com.hotel.info.domain.model.entity.Room;
import com.hotel.info.infrastructure.persistence.r2dbc.entity.RoomEntity;
import java.util.Set;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoomMapper {
  Room toModel(RoomEntity hotelPhotoEntity);
  RoomEntity toEntity(Room hotelPhoto);
  Set<RoomEntity> toEntitiesSet(Set<Room> hotelPhotos);
  Set<Room> toModelSet(Set<RoomEntity> hotelPhotoEntities);
}
