package com.hotel.info.domain.model.entity;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class RoomPhoto extends Photo{
  private Long id;
  private Long roomId;

  @Builder(builderMethodName = "roomPhotoBuilder")
  public RoomPhoto(Long id, Long roomId, String url, String hdUrl, String imageDescription,
                    String firstImageClass, String secondImageClass, boolean mainPhoto,
                    Float score, Integer classId, Integer classOrder, Long hotelId) {
    super(url, hdUrl, imageDescription, firstImageClass, secondImageClass,
          mainPhoto, score, classId, classOrder);
    this.roomId = hotelId;
    this.id = id;
  }
}
