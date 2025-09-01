package com.hotel.info.domain.port.outbound.repository;

import com.hotel.info.domain.model.entity.Hotel;
import reactor.core.publisher.Mono;

public interface HotelRepository {
  Mono<Hotel> save(Hotel hotel);
  Mono<Long> count();
  Mono<Boolean> hasElement();
}
