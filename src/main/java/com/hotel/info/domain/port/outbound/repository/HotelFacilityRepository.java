package com.hotel.info.domain.port.outbound.repository;

import com.hotel.info.domain.model.entity.HotelFacility;
import java.util.Set;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface HotelFacilityRepository {
  Mono<HotelFacility> save(HotelFacility hotelFacility);
  Flux<HotelFacility> saveAll(Set<HotelFacility> hotelFacilities);
}
