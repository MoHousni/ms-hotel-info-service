package com.hotel.info.infrastructure.persistence.r2dbc.repository.impl;

import com.hotel.info.domain.model.entity.View;
import com.hotel.info.domain.port.outbound.repository.ViewRepository;
import com.hotel.info.infrastructure.mapper.ViewMapper;
import com.hotel.info.infrastructure.persistence.r2dbc.repository.ViewR2dbcRepository;
import java.util.Set;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public class ViewRepositoryAdapter implements ViewRepository {

  private final ViewR2dbcRepository viewR2dbcRepository;
  private final ViewMapper viewMapper;

  public ViewRepositoryAdapter(ViewR2dbcRepository viewR2dbcRepository, ViewMapper viewMapper) {this.viewR2dbcRepository = viewR2dbcRepository;
    this.viewMapper = viewMapper;
  }

  @Override
  public Mono<View> save(View view) {
    return viewR2dbcRepository.save(viewMapper.toEntity(view)).map(viewMapper::toModel);
  }

  @Override
  public Flux<View> saveAll(Set<View> view) {
    return viewR2dbcRepository.saveAll(viewMapper.toEntitiesSet(view)).map(viewMapper::toModel);
  }
}
