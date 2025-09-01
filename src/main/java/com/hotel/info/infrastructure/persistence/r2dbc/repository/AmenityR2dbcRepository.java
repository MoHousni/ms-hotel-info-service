package com.hotel.info.infrastructure.persistence.r2dbc.repository;

import com.hotel.info.infrastructure.persistence.r2dbc.entity.AmenityEntity;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AmenityR2dbcRepository extends R2dbcRepository<AmenityEntity, Long> {}
