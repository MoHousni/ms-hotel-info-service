package com.hotel.info.infrastructure.persistence.r2dbc.repository.impl;

import com.hotel.info.domain.model.entity.Bed;
import com.hotel.info.domain.port.outbound.repository.BedRepository;
import com.hotel.info.infrastructure.mapper.BedMapper;
import com.hotel.info.infrastructure.persistence.r2dbc.repository.BedR2dbcRepository;
import java.util.Set;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public class BedRepositoryAdapter implements BedRepository {

  private final BedR2dbcRepository bedR2dbcRepository;
  private final BedMapper bedMapper;

  public BedRepositoryAdapter(BedR2dbcRepository bedR2dbcRepository, BedMapper bedMapper) {
    this.bedR2dbcRepository = bedR2dbcRepository;
    this.bedMapper = bedMapper;
  }

  @Override
  public Mono<Bed> save(Bed bed) {
    return bedR2dbcRepository.save(bedMapper.toEntity(bed)).map(bedMapper::toModel);
  }

  @Override
  public Flux<Bed> saveAll(Set<Bed> bed) {
    return bedR2dbcRepository.saveAll(bedMapper.toEntitiesSet(bed)).map(bedMapper::toModel);
  }
}
