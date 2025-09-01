package com.hotel.info.infrastructure.mapper;

import com.hotel.info.domain.model.entity.Address;
import com.hotel.info.infrastructure.persistence.r2dbc.entity.AddressEntity;
import java.util.Set;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AddressMapper {
  Address toModel(AddressEntity hotelPhotoEntity);
  AddressEntity toEntity(Address address);
  Set<AddressEntity> toEntitiesSet(Set<Address> hotelPhotos);
  Set<Address> toModelSet(Set<AddressEntity> hotelPhotoEntities);
}
