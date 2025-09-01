package com.hotel.info.infrastructure.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ExternalBedTypeDto {
  private Integer quantity;
  @JsonProperty("bed_type")
  private String bedType;
  @JsonProperty("bed_size")
  private String bedSize;
}
