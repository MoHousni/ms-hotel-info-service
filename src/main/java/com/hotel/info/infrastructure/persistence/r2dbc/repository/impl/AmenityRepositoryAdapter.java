package com.hotel.info.infrastructure.persistence.r2dbc.repository.impl;

import com.hotel.info.domain.model.entity.Amenity;
import com.hotel.info.domain.port.outbound.repository.AmenityRepository;
import com.hotel.info.infrastructure.mapper.AmenityMapper;
import com.hotel.info.infrastructure.persistence.r2dbc.entity.AmenityEntity;
import com.hotel.info.infrastructure.persistence.r2dbc.repository.AmenityR2dbcRepository;
import java.util.Set;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public class AmenityRepositoryAdapter implements AmenityRepository {
  private final AmenityR2dbcRepository amenityR2dbcRepository;
  private final AmenityMapper amenityMapper;

  public AmenityRepositoryAdapter(AmenityR2dbcRepository amenityR2dbcRepository, AmenityMapper amenityMapper) {
    this.amenityR2dbcRepository = amenityR2dbcRepository;
    this.amenityMapper = amenityMapper;
  }

  @Override
  public Mono<Amenity> save(Amenity amenity) {
    AmenityEntity amenityEntity = amenityMapper.toEntity(amenity);
    return amenityR2dbcRepository.save(amenityEntity).map(amenityMapper::toModel);
  }

  @Override
  public Flux<Amenity> saveAll(Set<Amenity> amenity) {
    Set<AmenityEntity> amenityEntities = amenityMapper.toEntitiesSet(amenity);
    return amenityR2dbcRepository.saveAll(amenityEntities).map(amenityMapper::toModel);
  }
}
