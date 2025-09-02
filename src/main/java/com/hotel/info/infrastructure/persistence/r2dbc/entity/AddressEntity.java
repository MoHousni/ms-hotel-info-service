package com.hotel.info.infrastructure.persistence.r2dbc.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.relational.core.mapping.Table;

@Table("Address")
@Getter
@Setter
public class AddressEntity {

  @Id
  private Long        hotelId;  
  @Transient
  private HotelEntity hotelEntity;
  private String      address;
  private String      city;
  private String      state;
  private String      country;
  private String      postalCode;
}