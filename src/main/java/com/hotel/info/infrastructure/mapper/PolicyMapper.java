package com.hotel.info.infrastructure.mapper;

import com.hotel.info.domain.model.entity.Policy;
import com.hotel.info.infrastructure.persistence.r2dbc.entity.PolicyEntity;
import java.util.Set;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PolicyMapper {
  Policy toModel(PolicyEntity hotelPhotoEntity);
  PolicyEntity toEntity(Policy hotelPhoto);
  Set<PolicyEntity> toEntitiesSet(Set<Policy> hotelPhotos);
  Set<Policy> toModelSet(Set<PolicyEntity> hotelPhotoEntities);
}
