package com.hotel.info.infrastructure.persistence.r2dbc.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("Room_View")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RoomViewEntity {
  @Column(value = "view_id")
  private Long viewId;
  @Column(value = "room_id")
  private Long roomId;
}
