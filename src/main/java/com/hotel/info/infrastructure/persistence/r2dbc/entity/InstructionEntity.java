package com.hotel.info.infrastructure.persistence.r2dbc.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("Checkin_Instruction")
@Getter
@Setter
public class InstructionEntity {
  @Id
  private Long id;
  @Column("instruction_id")
  private Long instructionId;
  @Column("checkin_id")
  private Long checkinId;
  private String instruction;
}
