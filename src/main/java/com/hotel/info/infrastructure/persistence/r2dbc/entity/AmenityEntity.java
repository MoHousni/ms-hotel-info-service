package com.hotel.info.infrastructure.persistence.r2dbc.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Getter
@Setter
@Table("Amenity")
public class AmenityEntity {
  @Id
  private Long id;
  @Column(value = "room_id")
  private Long       roomId;
  @Transient
  private RoomEntity room;
  @Column(value = "amenities_id")
  private Long       amenitiesId;
  private String name;
  private Integer sort;

}
