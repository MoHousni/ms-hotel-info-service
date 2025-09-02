package com.hotel.info.infrastructure.mapper;

import com.hotel.info.domain.model.entity.RoomAmenity;
import com.hotel.info.infrastructure.persistence.r2dbc.entity.RoomAmenityEntity;
import java.util.Set;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoomAmenityMapper {
  RoomAmenity toModel(RoomAmenityEntity roomAmenityEntity);
  RoomAmenityEntity toEntity(RoomAmenity roomAmenity);
  Set<RoomAmenityEntity> toEntitiesSet(Set<RoomAmenity> roomAmenities);
  Set<RoomAmenity> toModelSet(Set<RoomAmenityEntity> roomAmenityEntities);
}
