package com.hotel.info.infrastructure.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ExternalRoomAmenityDto {
  @JsonProperty("amenities_id")
  private Long amenitiesId;
  private String name;
  private Integer sort;
}
