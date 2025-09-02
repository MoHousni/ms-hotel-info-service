package com.hotel.info.infrastructure.persistence.r2dbc.entity;

import java.util.Set;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("Checkin_Info")
@Getter
@Setter
public class CheckinEntity {

  @Id
  private Long                   hotelId;  // Using hotel_id as primary key (one-to-one relationship)
  @Transient
  private HotelEntity            hotel;
  private String                 checkinStart;
  private String                 checkinEnd;
  private String                 checkout;
  @Transient
  private Set<InstructionEntity> instructions;
  @Column(value = "special_instructions")
  private String                 specialInstructions;
}