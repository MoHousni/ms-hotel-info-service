package com.hotel.info.infrastructure.persistence.r2dbc.repository.impl;

import com.hotel.info.domain.model.entity.RoomPhoto;
import com.hotel.info.domain.port.outbound.repository.RoomPhotoRepository;
import com.hotel.info.infrastructure.mapper.RoomPhotoMapper;
import com.hotel.info.infrastructure.persistence.r2dbc.repository.RoomPhotoR2dbcRepository;
import java.util.Set;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public class RoomPhotoRepositoryAdapter implements RoomPhotoRepository {

  private final RoomPhotoR2dbcRepository roomPhotoR2dbcRepository;
  private final RoomPhotoMapper roomPhotoMapper;

  public RoomPhotoRepositoryAdapter(RoomPhotoR2dbcRepository roomPhotoR2dbcRepository, RoomPhotoMapper roomPhotoMapper) {
    this.roomPhotoR2dbcRepository = roomPhotoR2dbcRepository;
    this.roomPhotoMapper = roomPhotoMapper;
  }

  @Override
  public Mono<RoomPhoto> save(RoomPhoto roomPhoto) {
    return roomPhotoR2dbcRepository.save(roomPhotoMapper.toEntity(roomPhoto)).map(roomPhotoMapper::toModel);
  }

  @Override
  public Flux<RoomPhoto> saveAll(Set<RoomPhoto> roomPhoto) {
    return roomPhotoR2dbcRepository.saveAll(roomPhotoMapper.toEntitiesSet(roomPhoto)).map(roomPhotoMapper::toModel);
  }
}
