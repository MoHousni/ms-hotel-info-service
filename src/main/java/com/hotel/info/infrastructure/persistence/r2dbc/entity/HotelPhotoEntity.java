package com.hotel.info.infrastructure.persistence.r2dbc.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Getter
@Setter
@Table("Hotel_Photo")
public class HotelPhotoEntity {

  @Id
  private Long id;
  @Column(value = "hotel_id")
  private Long hotelId;
  @Transient
  private HotelEntity hotel;
  private String url;
  @Column("hd_url")
  private String hdUrl;
  @Column("image_description")
  private String imageDescription;
  @Column("image_class1")
  private String firstImageClass;
  @Column("image_class2")
  private String secondImageClass;
  @Column("main_photo")
  private boolean mainPhoto;
  private Float score;
  @Column("class_id")
  private Integer classId;
  @Column("class_order")
  private Integer classOrder;
}
