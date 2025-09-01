package com.hotel.info.domain.port.outbound.service;

import com.hotel.info.domain.model.entity.Hotel;
import com.hotel.info.domain.model.entity.Review;
import java.util.List;
import java.util.Map;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CupidServiceClient {
  Mono<Hotel> retrieveHotelProperties(Long id);
  Flux<Hotel> retrieveHotelByIds(List<Long> ids);
  Flux<Review> retrieveHotelReview(Long id, Integer reviewCount);
  Mono<Map<String, Object>> retrieveTranslation(Long id, String lang);
}
