package com.hotel.info.infrastructure.persistence.r2dbc.repository.impl;

import com.hotel.info.domain.model.entity.Checkin;
import com.hotel.info.domain.port.outbound.repository.CheckinRepository;
import com.hotel.info.infrastructure.mapper.CheckinMapper;
import com.hotel.info.infrastructure.persistence.r2dbc.repository.CheckinR2dbcRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public class CheckinRepositoryAdapter implements CheckinRepository {

  private final CheckinR2dbcRepository checkinR2DbcRepository;
  private final CheckinMapper          checkinMapper;

  public CheckinRepositoryAdapter(CheckinR2dbcRepository checkinR2DbcRepository, CheckinMapper checkinMapper) {
    this.checkinR2DbcRepository = checkinR2DbcRepository;
    this.checkinMapper = checkinMapper;
  }

  @Override
  public Mono<Checkin> save(Checkin checkin) {
    return checkinR2DbcRepository.save(checkinMapper.toEntity(checkin)).map(checkinMapper::toModel);
  }
}
