package com.hotel.info.domain.model.entity;

import java.time.Instant;
import java.util.Map;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class HotelTranslation {
  private Long hotelId;
  private String language;
  private Map<String, Object> translatedData;
  private Instant createdAt;
  private Instant updatedAt;
}