package com.hotel.info.infrastructure.persistence.r2dbc.repository.impl;

import com.hotel.info.domain.model.entity.Address;
import com.hotel.info.domain.port.outbound.repository.AddressRepository;
import com.hotel.info.infrastructure.mapper.AddressMapper;
import com.hotel.info.infrastructure.persistence.r2dbc.entity.AddressEntity;
import com.hotel.info.infrastructure.persistence.r2dbc.repository.AddressR2dbcRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public class AddressRepositoryAdapter implements AddressRepository {

  private final AddressR2dbcRepository addressR2dbcRepository;
  private final AddressMapper addressMapper;

  public AddressRepositoryAdapter(AddressR2dbcRepository addressR2dbcRepository, AddressMapper addressMapper) {this.addressR2dbcRepository = addressR2dbcRepository;
    this.addressMapper = addressMapper;
  }

  @Override
  public Mono<Address> save(Address address) {
    AddressEntity addressEntity = addressMapper.toEntity(address);
    return addressR2dbcRepository.save(addressEntity).map(addressMapper::toModel);
  }
}
