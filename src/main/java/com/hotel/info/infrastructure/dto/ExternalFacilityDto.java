package com.hotel.info.infrastructure.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ExternalFacilityDto {
  @JsonProperty("facility_id")
  private Long facilityId;
  private String name;
}
