package com.hotel.info.domain.model.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Photo {
  private String url;
  private String hdUrl;
  private String imageDescription;
  private String firstImageClass;
  private String secondImageClass;
  private boolean mainPhoto;
  private Float score;
  private Integer classId;
  private Integer classOrder;
}
