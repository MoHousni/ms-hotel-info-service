package com.hotel.info.infrastructure.persistence.r2dbc.repository.impl;

import com.hotel.info.domain.model.entity.RoomAmenity;
import com.hotel.info.domain.port.outbound.repository.RoomAmenityRepository;
import java.util.Set;
import lombok.extern.slf4j.Slf4j;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
@Slf4j
public class RoomAmenityRepositoryAdapter implements RoomAmenityRepository {

  final private DatabaseClient databaseClient;

  public RoomAmenityRepositoryAdapter(DatabaseClient databaseClient) {this.databaseClient = databaseClient;}

  @Override
  public Mono<RoomAmenity> save(RoomAmenity roomAmenity) {
    return upsertRoomAmenity(roomAmenity)
        .doOnSuccess(rv -> log.debug("Successfully saved/updated room-amenity association: {} -> {}", rv.getRoomId(), rv.getAmenitiesId()))
        .doOnError(error -> log.error("Failed to saved/updated room-amenity association: {} -> {}, because: {}", roomAmenity.getRoomId(), roomAmenity.getAmenitiesId(), error.getMessage()));

  }

  @Override
  public Flux<RoomAmenity> saveAll(Set<RoomAmenity> roomAmenities) {
    return Flux.fromIterable(roomAmenities)
               .flatMap(this::save)
               .onErrorContinue(((error, roomAmenity) -> log.warn("Failed to save room-amenity association, continuing: {}", error.getMessage())));
  }

  private Mono<RoomAmenity> upsertRoomAmenity(RoomAmenity roomAmenity) {
    String upsertSql = """
        INSERT INTO Room_Amenity (amenities_id, room_id)
        VALUES (:amenitiesId, :roomId)
        ON CONFLICT (amenities_id, room_id)
        DO NOTHING
        """;
    return databaseClient.sql(upsertSql)
                         .bind("amenitiesId", roomAmenity.getAmenitiesId())
                         .bind("roomId", roomAmenity.getRoomId())
                         .fetch()
                         .rowsUpdated()
                         .then(Mono.just(roomAmenity));
  }
}
