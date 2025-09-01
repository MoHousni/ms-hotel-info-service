package com.hotel.info.infrastructure.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Set;
import lombok.Data;

@Data
public class ExternalCheckinDto {

  @JsonProperty("checkin_start")
  private String                      checkinStart;
  @JsonProperty("checkin_end")
  private String                      checkinEnd;
  private String                      checkout;
  private Set<ExternalInstructionDto> instructions;
  @JsonProperty("special_instructions")
  private String                      specialInstructions;
}
