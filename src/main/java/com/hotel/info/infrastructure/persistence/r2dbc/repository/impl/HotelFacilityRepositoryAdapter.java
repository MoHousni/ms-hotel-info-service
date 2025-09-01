package com.hotel.info.infrastructure.persistence.r2dbc.repository.impl;

import com.hotel.info.domain.model.entity.HotelFacility;
import com.hotel.info.domain.port.outbound.repository.HotelFacilityRepository;
import com.hotel.info.infrastructure.mapper.HotelFacilityMapper;
import com.hotel.info.infrastructure.persistence.r2dbc.repository.HotelFacilityR2dbcRepository;
import java.util.Set;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public class HotelFacilityRepositoryAdapter implements HotelFacilityRepository {

  private final HotelFacilityR2dbcRepository facilityR2dbcRepository;
  private final HotelFacilityMapper hotelFacilityMapper;

  public HotelFacilityRepositoryAdapter(HotelFacilityR2dbcRepository facilityR2dbcRepository, HotelFacilityMapper hotelFacilityMapper) {
    this.facilityR2dbcRepository = facilityR2dbcRepository;
    this.hotelFacilityMapper = hotelFacilityMapper;
  }

  @Override
  public Mono<HotelFacility> save(HotelFacility hotelFacility) {
    return facilityR2dbcRepository.save(hotelFacilityMapper.toEntity(hotelFacility)).map(hotelFacilityMapper::toModel);
  }

  @Override
  public Flux<HotelFacility> saveAll(Set<HotelFacility> hotelFacilities) {
    return facilityR2dbcRepository.saveAll(hotelFacilityMapper.toEntitiesSet(hotelFacilities)).map(hotelFacilityMapper::toModel);
  }
}
