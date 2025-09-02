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
  private Long facilityId;
  private String name;

  public Long getId() {
    return facilityId;
  }

  public void setId(Long id) {
    this.facilityId = id;
  }
}