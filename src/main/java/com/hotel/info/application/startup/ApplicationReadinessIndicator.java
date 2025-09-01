package com.hotel.info.application.startup;


import com.hotel.info.domain.port.outbound.repository.HotelRepository;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.ReactiveHealthIndicator;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@Slf4j
public class ApplicationReadinessIndicator implements ReactiveHealthIndicator {

  private final HotelRepository hotelRepository;
  @Getter
  private volatile boolean dataLoaded = false;

  public ApplicationReadinessIndicator(HotelRepository hotelRepository) {
    this.hotelRepository = hotelRepository;
  }
  @Override
  public Mono<Health> health() {
    return hotelRepository.count()
        .map(count -> {
          dataLoaded = count > 0;
          return dataLoaded ? Health.up()
                                    .withDetail("Hotels", count)
                                    .withDetail("status", "data loaded successfully").build()
                            : Health.down()
                                    .withDetail("Hotels", 0)
                                    .withDetail("status", "No data loaded yet").build();
        })
        .onErrorReturn(Health.down().withDetail("error", "Database connexion failed").build());
  }

}
