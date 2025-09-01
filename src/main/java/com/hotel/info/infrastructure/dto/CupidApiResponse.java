package com.hotel.info.infrastructure.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class CupidApiResponse {
  @JsonProperty("data")
  private ExternalHotelDto data;
}
