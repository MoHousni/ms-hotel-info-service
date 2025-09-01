package com.hotel.info.infrastructure.persistence.r2dbc.repository.impl;

import com.hotel.info.domain.model.entity.Facility;
import com.hotel.info.domain.port.outbound.repository.FacilityRepository;
import com.hotel.info.infrastructure.mapper.FacilityMapper;
import com.hotel.info.infrastructure.persistence.r2dbc.repository.FacilityR2dbcRepository;
import java.util.Set;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public class FacilityRepositoryAdapter implements FacilityRepository {

  private final FacilityR2dbcRepository facilityR2dbcRepository;
  private final FacilityMapper facilityMapper;

  public FacilityRepositoryAdapter(FacilityR2dbcRepository facilityR2dbcRepository, FacilityMapper facilityMapper) {
    this.facilityR2dbcRepository = facilityR2dbcRepository;
    this.facilityMapper = facilityMapper;

  }

  @Override
  public Mono<Facility> save(Facility facility) {
    return facilityR2dbcRepository.save(facilityMapper.toEntity(facility)).map(facilityMapper::toModel);
  }

  @Override
  public Flux<Facility> saveAll(Set<Facility> facilities) {
    return facilityR2dbcRepository.saveAll(facilityMapper.toEntitiesSet(facilities)).map(facilityMapper::toModel);
  }
}
