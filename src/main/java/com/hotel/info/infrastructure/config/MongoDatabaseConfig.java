package com.hotel.info.infrastructure.config;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.r2dbc.repository.config.EnableR2dbcRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableR2dbcRepositories(basePackages = "com.hotel.info.infrastructure.persistence.mongo.repository")
@EnableTransactionManagement
@EntityScan(basePackages = "com.hotel.info.infrastructure.persistence.mongo.entity")
public class MongoDatabaseConfig {}
