package com.hotel.info.infrastructure.persistence.r2dbc.repository.impl;

import com.hotel.info.domain.model.entity.Hotel;
import com.hotel.info.domain.port.outbound.repository.HotelRepository;
import com.hotel.info.infrastructure.mapper.HotelMapper;
import com.hotel.info.infrastructure.persistence.r2dbc.entity.HotelEntity;
import com.hotel.info.infrastructure.persistence.r2dbc.repository.HotelR2dbcRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public class HotelRepositoryAdapter implements HotelRepository {

  private final HotelR2dbcRepository hotelR2dbcRepository;
  private final HotelMapper          hotelMapper;

  public HotelRepositoryAdapter(HotelR2dbcRepository hotelR2dbcRepository, HotelMapper hotelMapper) {
    this.hotelR2dbcRepository = hotelR2dbcRepository;
    this.hotelMapper = hotelMapper;
  }
  @Override
  public Mono<Hotel> save(Hotel hotel) {
    HotelEntity hotelEntity = hotelMapper.toHotelEntity(hotel);
    return hotelR2dbcRepository.save(hotelEntity).map(hotelMapper::toHotel);
  }

  @Override
  public Mono<Long> count() {
    return hotelR2dbcRepository.count();
  }

  @Override
  public Mono<Boolean> hasElement() {
    return hotelR2dbcRepository.count().hasElement();
  }
}
