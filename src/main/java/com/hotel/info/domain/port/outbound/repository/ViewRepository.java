package com.hotel.info.domain.port.outbound.repository;

import com.hotel.info.domain.model.entity.View;
import java.util.Set;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ViewRepository {
  Mono<View> save(View view);
  Flux<View> saveAll(Set<View> view);
}
