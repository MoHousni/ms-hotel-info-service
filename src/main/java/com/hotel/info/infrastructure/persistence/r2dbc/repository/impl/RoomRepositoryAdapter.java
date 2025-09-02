package com.hotel.info.infrastructure.persistence.r2dbc.repository.impl;

import com.hotel.info.domain.model.entity.Room;
import com.hotel.info.domain.port.outbound.repository.RoomRepository;
import com.hotel.info.infrastructure.mapper.RoomMapper;
import java.util.Set;
import lombok.extern.slf4j.Slf4j;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.r2dbc.core.DatabaseClient.GenericExecuteSpec;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
@Slf4j
public class RoomRepositoryAdapter implements RoomRepository {
  private final DatabaseClient databaseClient;
  private final RoomMapper roomMapper;

  public RoomRepositoryAdapter(DatabaseClient databaseClient, RoomMapper roomMapper) {
    this.databaseClient = databaseClient;
    this.roomMapper = roomMapper;
  }

  @Override
  public Mono<Room> save(Room room) {
    return upsertRoom(room)
        .doOnSuccess(r -> log.debug("Successfully saved/updated room with ID: {}", r.getRoomId()))
        .doOnError(error -> log.error("Failed to save room with ID: {}", room.getRoomId(), error));
  }

  @Override
  public Flux<Room> saveAll(Set<Room> rooms) {
    return Flux.fromIterable(rooms)
               .flatMap(this::save);
  }

  private GenericExecuteSpec bindNullable(GenericExecuteSpec spec, String parameter, Object value) {
    if (value == null) {
      return spec.bindNull(parameter, Object.class);
    } else {
      return spec.bind(parameter, value);
    }
  }

  private Mono<Room> upsertRoom(Room room) {
    String upsertSql = """
        INSERT INTO Room (
            room_id, hotel_id, room_name, description, room_size_square, room_size_unit,
            max_adults, max_children, max_occupancy, bed_relation
        ) VALUES (
            :roomId, :hotelId, :roomName, :description, :roomSizeSquare, :roomSizeUnit,
            :maxAdults, :maxChildren, :maxOccupancy, :bedRelation
        )
        ON CONFLICT (room_id) 
        DO UPDATE SET 
            hotel_id = EXCLUDED.hotel_id,
            room_name = EXCLUDED.room_name,
            description = EXCLUDED.description,
            room_size_square = EXCLUDED.room_size_square,
            room_size_unit = EXCLUDED.room_size_unit,
            max_adults = EXCLUDED.max_adults,
            max_children = EXCLUDED.max_children,
            max_occupancy = EXCLUDED.max_occupancy,
            bed_relation = EXCLUDED.bed_relation
        """;

    var spec = databaseClient.sql(upsertSql)
                             .bind("roomId", room.getRoomId())
                             .bind("hotelId", room.getHotelId());

    spec = bindNullable(spec, "roomName", room.getRoomName());
    spec = bindNullable(spec, "description", room.getDescription());
    spec = bindNullable(spec, "roomSizeSquare", room.getRoomSizeSquare());
    spec = bindNullable(spec, "roomSizeUnit", room.getRoomSizeUnit());
    spec = bindNullable(spec, "maxAdults", room.getMaxAdults());
    spec = bindNullable(spec, "maxChildren", room.getMaxChildren());
    spec = bindNullable(spec, "maxOccupancy", room.getMaxOccupancy());
    spec = bindNullable(spec, "bedRelation", room.getBedRelation());

    return spec.fetch()
               .rowsUpdated()
               .then(Mono.just(room));
  }
}