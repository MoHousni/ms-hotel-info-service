package com.hotel.info.infrastructure.persistence.r2dbc.repository.impl;

import com.hotel.info.domain.model.entity.Policy;
import com.hotel.info.domain.port.outbound.repository.PolicyRepository;
import com.hotel.info.infrastructure.mapper.PolicyMapper;
import com.hotel.info.infrastructure.persistence.r2dbc.repository.PolicyR2dbcRepository;
import java.util.Set;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public class PolicyRepositoryAdapter implements PolicyRepository {

  private final PolicyR2dbcRepository policyR2dbcRepository;
  private final PolicyMapper policyMapper;

  public PolicyRepositoryAdapter(PolicyR2dbcRepository policyR2dbcRepository, PolicyMapper policyMapper) {
    this.policyR2dbcRepository = policyR2dbcRepository;
    this.policyMapper = policyMapper;
  }


  @Override
  public Mono<Policy> save(Policy policy) {
    return policyR2dbcRepository.save(policyMapper.toEntity(policy)).map(policyMapper::toModel);
  }

  @Override
  public Flux<Policy> saveAll(Set<Policy> policies) {
    return policyR2dbcRepository.saveAll(policyMapper.toEntitiesSet(policies)).map(policyMapper::toModel);
  }
}
