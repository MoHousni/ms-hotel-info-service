package com.hotel.info.infrastructure.persistence.mongo.repository;


import com.hotel.info.infrastructure.persistence.mongo.entity.HotelTranslationDoc;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HotelTransMongoRepository extends ReactiveMongoRepository<HotelTranslationDoc, String> {}
