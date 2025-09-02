package com.hotel.info.domain.model.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Instruction {
  private Long instructionId;
  private String instruction;

  public Long getId() {
    return instructionId;
  }

  public void setId(Long id) {
    this.instructionId = id;
  }
}
