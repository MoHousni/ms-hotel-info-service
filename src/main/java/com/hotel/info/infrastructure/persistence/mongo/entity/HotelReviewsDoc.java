package com.hotel.info.infrastructure.persistence.mongo.entity;

import com.hotel.info.domain.model.entity.Review;
import java.time.Instant;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collation = "hotel_reviews")
@Getter
@Setter
public class HotelReviewsDoc {

  @Id
  private String id;

  private Long         hotelId;
  private List<Review> reviews;
  private Instant      createdAt;
  private Instant updatedAt;
}
