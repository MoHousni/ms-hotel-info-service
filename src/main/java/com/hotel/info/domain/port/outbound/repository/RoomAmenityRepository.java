package com.hotel.info.domain.port.outbound.repository;

import com.hotel.info.domain.model.entity.RoomAmenity;
import java.util.Set;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface RoomAmenityRepository {
  Mono<RoomAmenity> save(RoomAmenity roomAmenity);
  Flux<RoomAmenity> saveAll(Set<RoomAmenity> roomAmenities);
}
