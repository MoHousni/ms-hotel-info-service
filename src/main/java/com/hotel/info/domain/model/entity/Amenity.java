package com.hotel.info.domain.model.entity;

import lombok.Data;

@Data
public class Amenity {
  private Long id;
  private Long amenitiesId;
  private Long roomId;
  private String name;
  private Integer sort;
}
