package com.hotel.info.infrastructure.persistence.r2dbc.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Getter
@Setter
@Table("Amenity")
public class AmenityEntity {
  @Id
  @Column(value = "amenities_id")
  private Long       amenitiesId;  // Using external amenities_id as primary key
  private String name;
  private Integer sort;

}