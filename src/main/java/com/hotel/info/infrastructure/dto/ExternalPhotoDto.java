package com.hotel.info.infrastructure.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ExternalPhotoDto {
  private String url;
  @JsonProperty("hd_url")
  private String hdUrl;
  @JsonProperty("image_description")
  private String imageDescription;
  @JsonProperty("image_class1")
  private String firstImageClass;
  @JsonProperty("image_class2")
  private String secondImageClass;
  @JsonProperty("main_photo")
  private boolean mainPhoto;
  private Float score;
  @JsonProperty("class_id")
  private Integer classId;
  @JsonProperty("class_order")
  private Integer classOrder;
}
