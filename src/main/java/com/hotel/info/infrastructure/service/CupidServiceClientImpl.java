package com.hotel.info.infrastructure.service;

import com.hotel.info.domain.model.entity.Hotel;
import com.hotel.info.domain.model.entity.Review;
import com.hotel.info.domain.port.outbound.service.CupidServiceClient;
import com.hotel.info.infrastructure.dto.ExternalHotelDto;
import com.hotel.info.infrastructure.dto.ExternalReviewDto;
import com.hotel.info.infrastructure.mapper.ExternalDtoConverter;
import com.hotel.info.infrastructure.mapper.ReviewMapper;
import java.util.List;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@Slf4j
public class CupidServiceClientImpl implements CupidServiceClient {

  private final WebClient            cupidWebClient;
  private final ReviewMapper         reviewMapper;
  private final ExternalDtoConverter externalDtoConverter;


  public CupidServiceClientImpl(WebClient cupidWebClient, ReviewMapper reviewMapper, ExternalDtoConverter externalDtoConverter) {
    this.cupidWebClient = cupidWebClient;
    this.reviewMapper = reviewMapper;
    this.externalDtoConverter = externalDtoConverter;
  }
  @Override
  public Mono<Hotel> retrieveHotelProperties(Long id) {
    return cupidWebClient.get().uri("/property/{id}", id).retrieve()
                         .onStatus(HttpStatusCode::is4xxClientError, clientResponse -> clientResponse.bodyToMono(String.class)
                                                                                                     .doOnNext(body -> log.warn("4xx Response body for ID {}: {}", id, body))
                                                                                                     .then(Mono.empty()))
                         .onStatus(HttpStatusCode::is5xxServerError, clientResponse -> Mono.error(new RuntimeException("External API error")))
                         .bodyToMono(ExternalHotelDto.class).map(externalDtoConverter::convertToHotel);
  }

  @Override
  public Flux<Hotel> retrieveHotelByIds(List<Long> ids) {
    return Flux.fromIterable(ids).flatMap(this::retrieveHotelProperties);
  }

  @Override
  public Flux<Review> retrieveHotelReview(Long id, Integer reviewCount) {
    return cupidWebClient.get().uri("/property/reviews/{id}/{reviewCount}", id, reviewCount).retrieve()
        .bodyToFlux(ExternalReviewDto.class).map(reviewMapper::toReview);
  }

  @Override
  public Mono<Map<String, Object>> retrieveTranslation(Long id, String lang) {
    return cupidWebClient.get().uri("/property/{id}/lang/{lang}", id, lang).retrieve()
        .bodyToMono(new ParameterizedTypeReference<Map<String, Object>>() {});
  }
}
