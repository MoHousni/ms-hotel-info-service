package com.hotel.info.infrastructure.persistence.r2dbc.repository.impl;

import com.hotel.info.domain.model.entity.RoomView;
import com.hotel.info.domain.port.outbound.repository.RoomViewRepository;
import java.util.Set;
import lombok.extern.slf4j.Slf4j;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
@Slf4j
public class RoomViewRepositoryAdapter implements RoomViewRepository {

  final private DatabaseClient databaseClient;

  public RoomViewRepositoryAdapter(DatabaseClient databaseClient) {this.databaseClient = databaseClient;}

  @Override
  public Mono<RoomView> save(RoomView roomView) {
    return upsertRoomView(roomView)
        .doOnSuccess(rv -> log.debug("Successfully saved/updated room-view association: {} -> {}", rv.getRoomId(), rv.getViewId()))
        .doOnError(error -> log.error("Failed to saved/updated room-view association: {} -> {} because: {}", roomView.getRoomId(), roomView.getViewId(), error.getMessage()));
  }

  @Override
  public Flux<RoomView> saveAll(Set<RoomView> roomViews) {
    return Flux.fromIterable(roomViews)
        .flatMap(this::save)
        .onErrorContinue(((error, roomView) -> log.warn("Failed to save room-view association, continuing: {}", error.getMessage())));
  }

  private Mono<RoomView> upsertRoomView(RoomView roomView) {
    String upsertSql = """
        INSERT INTO Room_View (view_id, room_id)
        VALUES (:viewId, :roomId)
        ON CONFLICT (view_id, room_id)
        DO NOTHING
        """;
    return databaseClient.sql(upsertSql)
        .bind("viewId", roomView.getViewId())
        .bind("roomId", roomView.getRoomId())
        .fetch()
        .rowsUpdated()
        .then(Mono.just(roomView));
  }
}
