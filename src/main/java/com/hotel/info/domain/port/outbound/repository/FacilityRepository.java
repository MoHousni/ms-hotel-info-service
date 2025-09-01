package com.hotel.info.domain.port.outbound.repository;

import com.hotel.info.domain.model.entity.Facility;
import java.util.Set;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface FacilityRepository {
  Mono<Facility> save(Facility facility);
  Flux<Facility> saveAll(Set<Facility> facilities);
}
