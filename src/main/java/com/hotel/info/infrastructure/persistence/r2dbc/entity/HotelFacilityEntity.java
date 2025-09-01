package com.hotel.info.infrastructure.persistence.r2dbc.entity;


import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("Hotel_Facility")
@Getter
@Setter
public class HotelFacilityEntity {

  @Id
  private Long id;
  @Column(value = "hotel_id")
  private Long hotelId;
  @Column(value = "facility_id")
  private Long facilityId;
}
