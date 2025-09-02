package com.hotel.info.domain.model.entity;

import java.util.Set;
import lombok.Data;

@Data
public class Room {

  
  private Long         roomId;  
  private String       roomName;
  private String       description;
  private Integer      roomSizeSquare;
  private String       roomSizeUnit;
  private Long         hotelId;
  private Integer      maxAdults;
  private Integer      maxChildren;
  private Integer      maxOccupancy;
  private String       bedRelation;
  private Set<Bed>     bedTypes;
  private Set<Amenity>   roomAmenities;
  private Set<RoomPhoto> photos;
  private Set<View>      views;

  
  public Long getId() {
    return roomId;
  }

  public void setId(Long id) {
    this.roomId = id;
  }
}