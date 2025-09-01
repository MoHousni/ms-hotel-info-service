package com.hotel.info.domain.port.outbound.repository;

import com.hotel.info.domain.model.entity.Amenity;
import java.util.Set;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface AmenityRepository {
  Mono<Amenity> save(Amenity amenity);
  Flux<Amenity> saveAll(Set<Amenity> amenity);
}
