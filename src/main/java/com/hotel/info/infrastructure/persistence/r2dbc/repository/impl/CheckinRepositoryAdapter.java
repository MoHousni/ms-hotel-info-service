package com.hotel.info.infrastructure.persistence.r2dbc.repository.impl;

import com.hotel.info.domain.model.entity.Checkin;
import com.hotel.info.domain.port.outbound.repository.CheckinRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.r2dbc.core.DatabaseClient.GenericExecuteSpec;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
@Slf4j
public class CheckinRepositoryAdapter implements CheckinRepository {

  private final DatabaseClient databaseClient;

  public CheckinRepositoryAdapter(DatabaseClient databaseClient) {
    this.databaseClient = databaseClient;
  }

  @Override
  public Mono<Checkin> save(Checkin checkin) {
    return upsertCheckin(checkin)
        .doOnSuccess(c -> log.debug("Successfully saved/updated checkin for hotel ID: {}", c.getHotelId()))
        .doOnError(error -> log.error("Failed to save checkin for hotel ID: {}", checkin.getHotelId(), error));
  }

  private GenericExecuteSpec bindNullable(GenericExecuteSpec spec, String parameter, Object value) {
    if (value != null) {
      return spec.bind(parameter, value);
    } else {
      return spec.bindNull(parameter, Object.class);
    }
  }

  private Mono<Checkin> upsertCheckin(Checkin checkin) {
    String upsertSql = """
        INSERT INTO Checkin_Info (hotel_id, checkin_start, checkin_end, checkout, special_instructions) 
        VALUES (:hotelId, :checkinStart, :checkinEnd, :checkout, :specialInstructions)
        ON CONFLICT (hotel_id) 
        DO UPDATE SET 
            checkin_start = EXCLUDED.checkin_start,
            checkin_end = EXCLUDED.checkin_end,
            checkout = EXCLUDED.checkout,
            special_instructions = EXCLUDED.special_instructions
        """;

    var spec = databaseClient.sql(upsertSql)
                             .bind("hotelId", checkin.getHotelId());

    spec = bindNullable(spec, "checkinStart", checkin.getCheckinStart());
    spec = bindNullable(spec, "checkinEnd", checkin.getCheckinEnd());
    spec = bindNullable(spec, "checkout", checkin.getCheckout());
    spec = bindNullable(spec, "specialInstructions", checkin.getSpecialInstructions());


    return spec.fetch()
               .rowsUpdated()
               .then(Mono.just(checkin));
  }
}