package com.hotel.info.domain.port.outbound.repository;

import com.hotel.info.domain.model.entity.Checkin;
import reactor.core.publisher.Mono;

public interface CheckinRepository {
  Mono<Checkin> save(Checkin checkin);
}
