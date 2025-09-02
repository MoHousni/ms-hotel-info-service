package com.hotel.info.infrastructure.persistence.r2dbc.entity;

import java.util.List;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("Room")
@Getter
@Setter
public class RoomEntity {
  @Id
  @Column("room_id")
  private Long roomId;  // Using external room_id as primary key
  private Long hotelId;
  @Transient
  private HotelEntity hotel;

  @Column("room_name")
  private String roomName;
  private String description;
  @Column("room_size_square")
  private Integer roomSizeSquare;
  @Column("room_size_unit")
  private String roomSizeUnit;
  @Column("max_adults")
  private Integer maxAdults;
  @Column("max_children")
  private Integer maxChildren;
  @Column("max_occupancy")
  private Integer maxOccupancy;
  @Column("bed_relation")
  private String bedRelation;

  @Transient
  private List<AmenityEntity> roomAmenities;
  @Transient
  private List<BedEntity>     bedTypes;
  @Transient
  private List<ViewEntity>    views;
  @Transient
  private List<HotelPhotoEntity> photos;
}