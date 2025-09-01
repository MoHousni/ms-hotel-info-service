package com.hotel.info.domain.port.outbound.repository;

import com.hotel.info.domain.model.entity.HotelPhoto;
import java.util.Set;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface HotelPhotoRepository {
  Mono<HotelPhoto> save(HotelPhoto hotelPhoto);
  Flux<HotelPhoto> saveAll(Set<HotelPhoto> hotelPhotos);
}
