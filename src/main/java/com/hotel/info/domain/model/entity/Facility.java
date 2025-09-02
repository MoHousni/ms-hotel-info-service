package com.hotel.info.domain.model.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Facility {
  // Remove the auto-generated id field, use facilityId as the primary key
  private Long facilityId;  // This is now the primary key
  private String name;

  // Convenience method to get the ID (for consistency)
  public Long getId() {
    return facilityId;
  }

  public void setId(Long id) {
    this.facilityId = id;
  }
}