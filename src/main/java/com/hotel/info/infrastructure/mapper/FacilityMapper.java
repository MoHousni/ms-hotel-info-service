package com.hotel.info.infrastructure.mapper;

import com.hotel.info.domain.model.entity.Facility;
import com.hotel.info.infrastructure.persistence.r2dbc.entity.FacilityEntity;
import java.util.Set;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface FacilityMapper {
  Facility toModel(FacilityEntity hotelPhotoEntity);
  FacilityEntity toEntity(Facility hotelPhoto);
  Set<FacilityEntity> toEntitiesSet(Set<Facility> hotelPhotos);
  Set<Facility> toModelSet(Set<FacilityEntity> hotelPhotoEntities);
}
