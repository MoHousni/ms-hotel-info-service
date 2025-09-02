package com.hotel.info.infrastructure.mapper;

import com.hotel.info.domain.model.entity.Amenity;
import com.hotel.info.infrastructure.persistence.r2dbc.entity.AmenityEntity;
import java.util.Set;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AmenityMapper {
  Amenity toModel(AmenityEntity amenityEntity);
  AmenityEntity toEntity(Amenity amenity);
  Set<AmenityEntity> toEntitiesSet(Set<Amenity> amenities);
  Set<Amenity> toModelSet(Set<AmenityEntity> amenityEntities);
}
