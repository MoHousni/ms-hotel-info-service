package com.hotel.info.infrastructure.mapper;

import com.hotel.info.domain.model.entity.Bed;
import com.hotel.info.infrastructure.persistence.r2dbc.entity.BedEntity;
import java.util.Set;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BedMapper {
  Bed toModel(BedEntity hotelPhotoEntity);
  BedEntity toEntity(Bed hotelPhoto);
  Set<BedEntity> toEntitiesSet(Set<Bed> hotelPhotos);
  Set<Bed> toModelSet(Set<BedEntity> hotelPhotoEntities);
}
