package com.hotel.info.domain.model.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@Setter
@Getter
@NoArgsConstructor
public class HotelPhoto extends Photo {
  private Long id;
  private Long hotelId;

  @Builder(builderMethodName = "hotelPhotoBuilder")
  public HotelPhoto(Long id, String url, String hdUrl, String imageDescription,
                    String firstImageClass, String secondImageClass, boolean mainPhoto,
                    Float score, Integer classId, Integer classOrder, Long hotelId) {
    super(url, hdUrl, imageDescription, firstImageClass, secondImageClass,
          mainPhoto, score, classId, classOrder);
    this.hotelId = hotelId;
    this.id = id;
  }
}
