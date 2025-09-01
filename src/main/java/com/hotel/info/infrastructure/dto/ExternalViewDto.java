package com.hotel.info.infrastructure.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ExternalViewDto {

  @JsonProperty("id")
  private Long   viewId;
  private String view;
}
