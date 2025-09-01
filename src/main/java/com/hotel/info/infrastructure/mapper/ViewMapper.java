package com.hotel.info.infrastructure.mapper;

import com.hotel.info.domain.model.entity.View;
import com.hotel.info.infrastructure.persistence.r2dbc.entity.ViewEntity;
import java.util.Set;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ViewMapper {
  View toModel(ViewEntity hotelPhotoEntity);
  ViewEntity toEntity(View hotelPhoto);
  Set<ViewEntity> toEntitiesSet(Set<View> hotelPhotos);
  Set<View> toModelSet(Set<ViewEntity> hotelPhotoEntities);
}
