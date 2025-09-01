package com.hotel.info.domain.model.entity;

import java.math.BigDecimal;
import java.time.Instant;
import lombok.Data;

@Data
public class Review {
  private Long       reviewId;
  private BigDecimal averageScore;
  private String     country;
  private String type;
  private String  name;
  private Instant date;
  private String  headline;
  private String language;
  private String pros;
  private String cons;
  private String source;
}
