package com.hotel.info.infrastructure.persistence.r2dbc.entity;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("Hotel_Facility")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HotelFacilityEntity {

  // Composite primary key - no separate ID needed
  @Column(value = "hotel_id")
  private Long hotelId;
  @Column(value = "facility_id")
  private Long facilityId;
}