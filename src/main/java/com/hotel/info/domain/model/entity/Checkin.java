package com.hotel.info.domain.model.entity;

import java.util.Set;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Checkin {
  private Long hotelId;
  private String checkinStart;
  private String checkinEnd;
  private String checkout;
  private Set<Instruction> instructions;
  private String specialInstructions;
}
