package com.hotel.info.infrastructure.persistence.r2dbc.repository.impl;

import com.hotel.info.domain.model.entity.HotelPhoto;
import com.hotel.info.domain.port.outbound.repository.HotelPhotoRepository;
import com.hotel.info.infrastructure.mapper.HotelPhotoMapper;
import com.hotel.info.infrastructure.persistence.r2dbc.entity.HotelPhotoEntity;
import com.hotel.info.infrastructure.persistence.r2dbc.repository.HotelPhotoR2dbcRepository;
import java.util.Set;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public class HotelPhotoRepositoryAdapter implements HotelPhotoRepository {

  private final HotelPhotoR2dbcRepository hotelPhotoR2dbcRepository;
  private final HotelPhotoMapper hotelPhotoMapper;

  public HotelPhotoRepositoryAdapter(HotelPhotoR2dbcRepository hotelPhotoR2dbcRepository, HotelPhotoMapper hotelPhotoMapper) {this.hotelPhotoR2dbcRepository = hotelPhotoR2dbcRepository;
    this.hotelPhotoMapper = hotelPhotoMapper;
  }

  @Override
  public Mono<HotelPhoto> save(HotelPhoto hotelPhoto) {
    return null;
  }

  @Override
  public Flux<HotelPhoto> saveAll(Set<HotelPhoto> hotelPhotos) {
    Set<HotelPhotoEntity> hotelPhotoEntities = hotelPhotoMapper.toEntitiesSet(hotelPhotos);
    return hotelPhotoR2dbcRepository.saveAll(hotelPhotoEntities).map(hotelPhotoMapper::toModel);
  }
}
