package com.hotel.info.infrastructure.mapper;

import com.hotel.info.domain.model.entity.RoomView;
import com.hotel.info.infrastructure.persistence.r2dbc.entity.RoomViewEntity;
import java.util.Set;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoomViewMapper {
  RoomView toModel(RoomViewEntity roomViewEntity);
  RoomViewEntity toEntity(RoomView roomView);
  Set<RoomViewEntity> toEntitiesSet(Set<RoomView> roomViews);
  Set<RoomView> toModelSet(Set<RoomViewEntity> roomViewEntities);
}
