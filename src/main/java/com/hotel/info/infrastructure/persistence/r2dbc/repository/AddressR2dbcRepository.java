package com.hotel.info.infrastructure.persistence.r2dbc.repository;

import com.hotel.info.infrastructure.persistence.r2dbc.entity.AddressEntity;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressR2dbcRepository extends R2dbcRepository<AddressEntity, Long> {}
