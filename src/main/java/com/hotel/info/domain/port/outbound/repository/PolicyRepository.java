package com.hotel.info.domain.port.outbound.repository;

import com.hotel.info.domain.model.entity.Policy;
import java.util.Set;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface PolicyRepository {
  Mono<Policy> save(Policy policy);
  Flux<Policy> saveAll(Set<Policy> policies);
}
