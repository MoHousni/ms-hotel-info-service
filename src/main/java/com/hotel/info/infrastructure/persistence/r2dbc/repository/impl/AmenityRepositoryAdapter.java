package com.hotel.info.infrastructure.persistence.r2dbc.repository.impl;

import com.hotel.info.domain.model.entity.Amenity;
import com.hotel.info.domain.port.outbound.repository.AmenityRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.util.Set;

@Repository
@Slf4j
public class AmenityRepositoryAdapter implements AmenityRepository {
  private final DatabaseClient databaseClient;

  public AmenityRepositoryAdapter(DatabaseClient databaseClient) {
    this.databaseClient = databaseClient;
  }

  @Override
  public Mono<Amenity> save(Amenity amenity) {
    return upsertAmenity(amenity)
        .doOnSuccess(a -> log.debug("Successfully saved/updated amenity with ID: {}", a.getAmenitiesId()))
        .doOnError(error -> log.error("Failed to save amenity with ID: {}", amenity.getAmenitiesId(), error));
  }

  @Override
  public Flux<Amenity> saveAll(Set<Amenity> amenities) {
    return Flux.fromIterable(amenities)
               .flatMap(this::save);
  }

  private DatabaseClient.GenericExecuteSpec bindNullable(DatabaseClient.GenericExecuteSpec spec, String parameter, Object value) {
    if (value == null) {
      return spec.bindNull(parameter, Object.class);
    } else {
      return spec.bind(parameter, value);
    }
  }

private Mono<Amenity> upsertAmenity(Amenity amenity) {
    String upsertSql = """
        INSERT INTO Amenity (amenities_id, name, sort) 
        VALUES (:amenitiesId, :name, :sort)
        ON CONFLICT (amenities_id) 
        DO UPDATE SET 
            name = EXCLUDED.name,
            sort = EXCLUDED.sort
        """;

    var spec = databaseClient.sql(upsertSql)
                             .bind("amenitiesId", amenity.getAmenitiesId());
    spec = bindNullable(spec, "name", amenity.getName());
    spec = bindNullable(spec, "sort", amenity.getSort());

    return spec.fetch().rowsUpdated().then(Mono.just(amenity));
  }
}