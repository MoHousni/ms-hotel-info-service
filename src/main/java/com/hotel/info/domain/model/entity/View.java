package com.hotel.info.domain.model.entity;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class View {

  // Remove the auto-generated id field, use viewId as the primary key
  private Long   viewId;  // This is now the primary key
  private String view;
  private Long   roomId;

  // Convenience method to get the ID (for consistency)
  public Long getId() {
    return viewId;
  }

  public void setId(Long id) {
    this.viewId = id;
  }
}