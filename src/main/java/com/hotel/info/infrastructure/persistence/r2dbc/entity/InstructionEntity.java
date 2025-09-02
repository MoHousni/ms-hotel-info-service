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
  @Column("instruction_id")
  private Long instructionId;  // Using external instruction_id as primary key
  @Column("checkin_hotel_id")
  private Long checkinHotelId;  // Reference to hotel (since checkin is 1:1 with hotel)
  private String instruction;
}