package com.hotel.info.domain.model.entity;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class View {

  private Long   viewId;
  private String view;
  private Long   roomId;

  public Long getId() {
    return viewId;
  }

  public void setId(Long id) {
    this.viewId = id;
  }
}