package com.hotel.info.infrastructure.persistence.r2dbc.repository.impl;

import com.hotel.info.domain.model.entity.Address;
import com.hotel.info.domain.port.outbound.repository.AddressRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
@Slf4j
public class AddressRepositoryAdapter implements AddressRepository {

  private final DatabaseClient databaseClient;

  public AddressRepositoryAdapter(DatabaseClient databaseClient) {
    this.databaseClient = databaseClient;
  }

  private DatabaseClient.GenericExecuteSpec bindNullable(DatabaseClient.GenericExecuteSpec spec, String parameter, Object value) {
    if (value == null) {
      return spec.bindNull(parameter, Object.class);
    } else {
      return spec.bind(parameter, value);
    }
  }

@Override
  public Mono<Address> save(Address address) {
    return upsertAddress(address)
        .doOnSuccess(a -> log.debug("Successfully saved/updated address for hotel ID: {}", a.getHotelId()))
        .doOnError(error -> log.error("Failed to save address for hotel ID: {}", address.getHotelId(), error));
  }

  private Mono<Address> upsertAddress(Address address) {
    String upsertSql = """
        INSERT INTO Address (hotel_id, address, city, state, country, postal_code) 
        VALUES (:hotelId, :address, :city, :state, :country, :postalCode)
        ON CONFLICT (hotel_id) 
        DO UPDATE SET 
            address = EXCLUDED.address,
            city = EXCLUDED.city,
            state = EXCLUDED.state,
            country = EXCLUDED.country,
            postal_code = EXCLUDED.postal_code
        """;

    var spec = databaseClient.sql(upsertSql)
                             .bind("hotelId", address.getHotelId());

    spec = bindNullable(spec, "address", address.getAddress());
    spec = bindNullable(spec, "city", address.getCity());
    spec = bindNullable(spec, "state", address.getState());
    spec = bindNullable(spec, "country", address.getCountry());
    spec = bindNullable(spec, "postalCode", address.getPostalCode());

    return spec.fetch()
               .rowsUpdated()
               .then(Mono.just(address));

  }
}