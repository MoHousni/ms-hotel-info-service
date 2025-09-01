package com.hotel.info.domain.model.entity;

import java.time.Instant;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class HotelReviews  {

  private String id;
  private Long         hotelId;
  private List<Review> reviews;
  private Instant      createdAt;
  private Instant updatedAt;
}
