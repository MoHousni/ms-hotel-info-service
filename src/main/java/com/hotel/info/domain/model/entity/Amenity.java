package com.hotel.info.domain.model.entity;

import lombok.Data;

@Data
public class Amenity {
  // Remove the auto-generated id field, use amenitiesId as the primary key
  private Long amenitiesId;  // This is now the primary key
  private Long roomId;
  private String name;
  private Integer sort;

  // Convenience method to get the ID (for consistency)
  public Long getId() {
    return amenitiesId;
  }

  public void setId(Long id) {
    this.amenitiesId = id;
  }
}