package com.hotel.info.infrastructure.persistence.r2dbc.repository;

import com.hotel.info.infrastructure.persistence.r2dbc.entity.FacilityEntity;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FacilityR2dbcRepository extends R2dbcRepository<FacilityEntity, Long> {}
