package com.hotel.info.infrastructure.persistence.r2dbc.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("Bed")
@Getter
@Setter
public class BedEntity {
  @Id
  private Long id;

  @Column(value = "room_id")
  private Long roomId;

  @Transient
  private RoomEntity room;
  private Integer    quantity;
  @Column("bed_type")
  private String bedType;
  @Column("bed_size")
  private String bedSize;
}
