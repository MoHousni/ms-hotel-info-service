package com.hotel.info.domain.model.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Policy {
  private Long id;
  private Long   hotelId;
  private String policyType;
  private String name;
  private String description;
  private String childAllowed;
  private String petAllowed;
  private String parking;
}
