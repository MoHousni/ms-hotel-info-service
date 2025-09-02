package com.hotel.info.infrastructure.persistence.r2dbc.repository.impl;

import com.hotel.info.domain.model.entity.HotelFacility;
import com.hotel.info.domain.port.outbound.repository.HotelFacilityRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.util.Set;

@Repository
@Slf4j
public class HotelFacilityRepositoryAdapter implements HotelFacilityRepository {

  private final DatabaseClient databaseClient;

  public HotelFacilityRepositoryAdapter(DatabaseClient databaseClient) {
    this.databaseClient = databaseClient;
  }

  @Override
  public Mono<HotelFacility> save(HotelFacility hotelFacility) {
    return upsertHotelFacility(hotelFacility)
        .doOnSuccess(hf -> log.debug("Successfully saved/updated hotel-facility association: {} -> {}",
                                     hf.getHotelId(), hf.getFacilityId()))
        .doOnError(error -> log.error("Failed to save hotel-facility association: {} -> {}",
                                      hotelFacility.getHotelId(), hotelFacility.getFacilityId(), error));
  }

  @Override
  public Flux<HotelFacility> saveAll(Set<HotelFacility> hotelFacilities) {
    return Flux.fromIterable(hotelFacilities)
               .concatMap(this::save) // Process sequentially to avoid deadlocks
               .onErrorContinue((error, hotelFacility) ->
                                    log.warn("Failed to save hotel-facility association, continuing: {}", error.getMessage()));
  }

  private Mono<HotelFacility> upsertHotelFacility(HotelFacility hotelFacility) {
    String upsertSql = """
        INSERT INTO Hotel_Facility (hotel_id, facility_id) 
        VALUES (:hotelId, :facilityId)
        ON CONFLICT (hotel_id, facility_id) 
        DO NOTHING
        """;

    return databaseClient.sql(upsertSql)
                         .bind("hotelId", hotelFacility.getHotelId())
                         .bind("facilityId", hotelFacility.getFacilityId())
                         .fetch()
                         .rowsUpdated()
                         .then(Mono.just(hotelFacility));
  }
}