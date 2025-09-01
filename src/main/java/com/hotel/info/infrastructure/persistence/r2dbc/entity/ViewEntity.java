package com.hotel.info.infrastructure.persistence.r2dbc.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("View")
@Data
public class ViewEntity {
  @Id
  private Long   id;
  @Column("view_id")
  private Long   viewId;
  @Column("room_id")
  private Long       roomId;
  @Transient
  private RoomEntity room;
  private String     view;
}
