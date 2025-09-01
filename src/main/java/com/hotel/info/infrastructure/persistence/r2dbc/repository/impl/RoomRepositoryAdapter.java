package com.hotel.info.infrastructure.persistence.r2dbc.repository.impl;

import com.hotel.info.domain.model.entity.Room;
import com.hotel.info.domain.port.outbound.repository.RoomRepository;
import com.hotel.info.infrastructure.mapper.RoomMapper;
import com.hotel.info.infrastructure.persistence.r2dbc.repository.RoomR2dbcRepository;
import java.util.Set;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public class RoomRepositoryAdapter implements RoomRepository {
  private final RoomR2dbcRepository roomR2dbcRepository;
  private final RoomMapper roomMapper;

  public RoomRepositoryAdapter(RoomR2dbcRepository roomR2dbcRepository, RoomMapper roomMapper) {
    this.roomR2dbcRepository = roomR2dbcRepository;
    this.roomMapper = roomMapper;
  }

  @Override
  public Mono<Room> save(Room room) {
    return roomR2dbcRepository.save(roomMapper.toEntity(room)).map(roomMapper::toModel);
  }

  @Override
  public Flux<Room> saveAll(Set<Room> room) {
    return roomR2dbcRepository.saveAll(roomMapper.toEntitiesSet(room)).map(roomMapper::toModel);
  }
}
