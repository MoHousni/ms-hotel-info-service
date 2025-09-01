package com.hotel.info.domain.port.outbound.repository;

import com.hotel.info.domain.model.entity.RoomPhoto;
import java.util.Set;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface RoomPhotoRepository {
  Mono<RoomPhoto> save(RoomPhoto roomPhoto);
  Flux<RoomPhoto> saveAll(Set<RoomPhoto> roomPhoto);

}
