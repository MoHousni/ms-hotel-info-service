package com.hotel.info.domain.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class HotelFacility {
  private Long hotelId;
  private Long facilityId;
}
