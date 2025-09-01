package com.hotel.info.infrastructure.mapper;

import com.hotel.info.domain.model.entity.Review;
import com.hotel.info.infrastructure.dto.ExternalReviewDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ReviewMapper {
  Review toReview(ExternalReviewDto externalReviewDto);
}
