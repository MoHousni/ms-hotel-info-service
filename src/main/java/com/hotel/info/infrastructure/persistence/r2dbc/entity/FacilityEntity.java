package com.hotel.info.infrastructure.persistence.r2dbc.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("Facility")
@Getter
@Setter
public class FacilityEntity {

  @Id
  private Long   id;
  @Column("facility_id")
  private Long   facilityId;
  private String name;
}
