package com.hotel.info.domain.model.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Address {
  private Long   hotelId;
  private String address;
  private String city;
  private String state;
  private String country;
  private String postalCode;
}
