package com.hotel.info.domain.port.outbound.repository;

import com.hotel.info.domain.model.entity.Bed;
import java.util.Set;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface BedRepository {
  Mono<Bed> save(Bed bed);
  Flux<Bed> saveAll(Set<Bed> bed);
}
