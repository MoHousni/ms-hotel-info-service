package com.hotel.info.domain.model.entity;

import lombok.Data;

@Data
public class Amenity {
  private Long amenitiesId;
  private Long roomId;
  private String name;
  private Integer sort;

  public Long getId() {
    return amenitiesId;
  }

  public void setId(Long id) {
    this.amenitiesId = id;
  }
}