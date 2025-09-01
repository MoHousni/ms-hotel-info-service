package com.hotel.info.infrastructure.mapper;

import com.hotel.info.domain.model.entity.HotelTranslation;
import com.hotel.info.infrastructure.persistence.mongo.entity.HotelTranslationDoc;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface HotelTranslationMapper {
  HotelTranslationDoc toDoc(HotelTranslation hotelTranslation);
  HotelTranslation toModel(HotelTranslationDoc hotelTranslationDoc);
}
