package com.hotel.info.infrastructure.persistence.r2dbc.repository.impl;

import com.hotel.info.domain.model.entity.Facility;
import com.hotel.info.domain.port.outbound.repository.FacilityRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.util.Set;

@Repository
@Slf4j
public class FacilityRepositoryAdapter implements FacilityRepository {

  private final DatabaseClient databaseClient;

  public FacilityRepositoryAdapter(DatabaseClient databaseClient) {
    this.databaseClient = databaseClient;
  }

  @Override
  public Mono<Facility> save(Facility facility) {
    return upsertFacility(facility)
        .doOnSuccess(f -> log.debug("Successfully saved/updated facility with ID: {}", f.getFacilityId()))
        .doOnError(error -> log.error("Failed to save facility with ID: {}", facility.getFacilityId(), error));
  }

  @Override
  public Flux<Facility> saveAll(Set<Facility> facilities) {
    return Flux.fromIterable(facilities)
               .flatMap(this::save);
  }

  private Mono<Facility> upsertFacility(Facility facility) {
    String upsertSql = """
        INSERT INTO Facility (facility_id, name) 
        VALUES (:facilityId, :name)
        ON CONFLICT (facility_id) 
        DO UPDATE SET name = EXCLUDED.name
        """;

    return databaseClient.sql(upsertSql)
                         .bind("facilityId", facility.getFacilityId())
                         .bind("name", facility.getName())
                         .fetch()
                         .rowsUpdated()
                         .then(Mono.just(facility));
  }
}