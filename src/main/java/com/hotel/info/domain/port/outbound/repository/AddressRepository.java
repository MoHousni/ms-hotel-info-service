package com.hotel.info.domain.port.outbound.repository;

import com.hotel.info.domain.model.entity.Address;
import reactor.core.publisher.Mono;

public interface AddressRepository {
  Mono<Address> save(Address address);
}
