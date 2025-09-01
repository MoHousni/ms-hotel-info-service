package com.hotel.info.infrastructure.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ExternalPolicyDto {
  @JsonProperty("policy_type")
  private String policyType;
  private String name;
  private String description;
  @JsonProperty("child_allowed")
  private String childAllowed;
  @JsonProperty("pets_allowed")
  private String petAllowed;
  private String parking;
}
