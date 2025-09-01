package com.hotel.info.domain.port.outbound.repository;

import com.hotel.info.domain.model.entity.HotelTranslation;
import reactor.core.publisher.Mono;

public interface HotelTranslationRepository {
  Mono<HotelTranslation> save(HotelTranslation hotelTranslation);
}
