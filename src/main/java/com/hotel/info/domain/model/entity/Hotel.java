package com.hotel.info.domain.model.entity;

import java.util.Set;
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
public class Hotel {

  
  private Long          hotelId;  
  private Long          cupidId;
  private String        mainImageTh;
  private String        hotelName;
  private String        hotelType;
  private Long          hotelTypeId;
  private Long          chainId;
  private String        chain;
  private Double        latitude;
  private Double        longitude;
  private String        phone;
  private String        fax;
  private String        email;
  private Address       address;
  private Integer       stars;
  private String        airportCode;
  private Float         rating;
  private Long        reviewCount;
  private Checkin     checkin;
  private String      parking;
  private Integer       groupRoomMin;
  private Boolean       childAllowed;
  private Boolean       petsAllowed;
  private Set<HotelPhoto>    photos;
  private String        description;
  private String        markdownDescription;
  private String        importantInfo;
  private Set<Facility> facilities;
  private Set<Policy>   policies;
  private Set<Room>     rooms;
  private Set<Review>   reviews;

  
  public Long getId() {
    return hotelId;
  }

  public void setId(Long id) {
    this.hotelId = id;
  }
}