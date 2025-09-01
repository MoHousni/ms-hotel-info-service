package com.hotel.info.infrastructure.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ExternalInstructionDto {
  @JsonProperty("id")
  private Long instructionId;
  private String instruction;
}
