package com.hotel.info.infrastructure.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ExternalAddressDto {
  private String address;
  private String city;
  private String state;
  private String country;
  @JsonProperty("postal_code")
  private String postalCode;
}
