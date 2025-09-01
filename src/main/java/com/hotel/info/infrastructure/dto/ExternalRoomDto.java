package com.hotel.info.infrastructure.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Set;
import lombok.Data;

@Data
public class ExternalRoomDto {

  @JsonProperty("id")
  private Long                        roomId;
  @JsonProperty("room_name")
  private String                      roomName;
  private String                      description;
  @JsonProperty("room_size_square")
  private Integer                     roomSizeSquare;
  @JsonProperty("room_size_unit")
  private String                      roomSizeUnit;
  @JsonProperty("hotel_id")
  private Long                        hotelId;
  @JsonProperty("max_adults")
  private Integer                     maxAdults;
  @JsonProperty("max_children")
  private Integer                     maxChildren;
  @JsonProperty("max_occupancy")
  private Integer                     maxOccupancy;
  @JsonProperty("bed_relation")
  private String                      bedRelation;
  @JsonProperty("bed_types")
  private Set<ExternalBedTypeDto>     bedTypes;
  @JsonProperty("room_amenities")
  private Set<ExternalRoomAmenityDto> roomAmenities;
  private Set<ExternalPhotoDto>       photos;
  private Set<ExternalViewDto>        views;
}
