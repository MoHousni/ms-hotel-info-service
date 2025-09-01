package com.hotel.info.domain.model.entity;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Bed {
  private Long id;
  private Long roomId;
  private Integer quantity;
  private String bedType;
  private String bedSize;
}
