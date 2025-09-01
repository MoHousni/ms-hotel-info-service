package com.hotel.info.infrastructure.persistence.mongo.repository.impl;

import com.hotel.info.domain.model.entity.HotelTranslation;
import com.hotel.info.domain.port.outbound.repository.HotelTranslationRepository;
import com.hotel.info.infrastructure.mapper.HotelTranslationMapper;
import com.hotel.info.infrastructure.persistence.mongo.entity.HotelTranslationDoc;
import com.hotel.info.infrastructure.persistence.mongo.repository.HotelTransMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public class HotelTransRepositoryImpl implements HotelTranslationRepository {

  private final HotelTransMongoRepository transMongoRepository;
  private final HotelTranslationMapper    hotelTranslationMapper;

  public HotelTransRepositoryImpl(HotelTransMongoRepository transMongoRepository, HotelTranslationMapper hotelTranslationMapper) {
    this.transMongoRepository = transMongoRepository;
    this.hotelTranslationMapper = hotelTranslationMapper;
  }


  @Override
  public Mono<HotelTranslation> save(HotelTranslation hotelTranslation) {
    HotelTranslationDoc hotelTranslationDoc = hotelTranslationMapper.toDoc(hotelTranslation);
    return transMongoRepository.save(hotelTranslationDoc).map(hotelTranslationMapper::toModel);
  }
}
