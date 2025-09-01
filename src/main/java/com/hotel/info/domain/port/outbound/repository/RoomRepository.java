package com.hotel.info.domain.port.outbound.repository;

import com.hotel.info.domain.model.entity.Room;
import java.util.Set;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface RoomRepository {
  Mono<Room> save(Room room);
  Flux<Room> saveAll(Set<Room> room);
}
