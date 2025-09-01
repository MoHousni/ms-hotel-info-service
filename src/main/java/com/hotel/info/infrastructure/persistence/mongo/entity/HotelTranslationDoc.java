package com.hotel.info.infrastructure.persistence.mongo.entity;

import java.time.Instant;
import java.util.Map;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "hotel_translations")
public class HotelTranslationDoc {
  @Id
  private String id;

  private Long hotelId;
  private String language;

  // Using Map to store the flexible translated data
  private Map<String, Object> translatedData;

  private Instant createdAt;
  private Instant updatedAt;
}