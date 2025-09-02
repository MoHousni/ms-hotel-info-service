package com.hotel.info.domain.port.outbound.repository;

import com.hotel.info.domain.model.entity.RoomView;
import java.util.Set;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface RoomViewRepository {
  Mono<RoomView> save(RoomView roomView);
  Flux<RoomView> saveAll(Set<RoomView> roomViews);

}
