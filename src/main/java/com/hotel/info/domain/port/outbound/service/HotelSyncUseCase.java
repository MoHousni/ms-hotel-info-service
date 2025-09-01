package com.hotel.info.domain.port.outbound.service;

import com.hotel.info.domain.model.entity.Hotel;
import reactor.core.publisher.Flux;

public interface HotelSyncUseCase {
  Flux<Hotel> syncHotelsFromCupid();
}
