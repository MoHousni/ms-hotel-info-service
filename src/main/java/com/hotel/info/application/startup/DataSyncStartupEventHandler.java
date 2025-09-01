package com.hotel.info.application.startup;

import com.hotel.info.domain.port.outbound.repository.HotelRepository;
import com.hotel.info.domain.port.outbound.service.HotelSyncUseCase;
import com.hotel.info.infrastructure.config.ApplicationProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@Slf4j
public class DataSyncStartupEventHandler {
  private final HotelSyncUseCase hotelSyncUseCase;
  private final ApplicationProperties applicationProperties;
  private final HotelRepository hotelRepository;

  public DataSyncStartupEventHandler(HotelSyncUseCase hotelSyncUseCase  , ApplicationProperties applicationProperties, HotelRepository hotelRepository) {
    this.hotelSyncUseCase = hotelSyncUseCase;
    this.applicationProperties = applicationProperties;
    this.hotelRepository = hotelRepository;
  }

  @EventListener(ApplicationReadyEvent.class)
  public void onApplicationReady() {
    if(!applicationProperties.getDataSync().isEnableOnStartup()) {
      log.info("DataSync is enabled, skipping application startup");
      return;
    }
    log.info("DataSync is enabled");
    hotelRepository.hasElement()
        .flatMap(hasElement -> {
          if(Boolean.FALSE.equals(hasElement)) {
            log.info("Database already contain data, skipping initial sync");
            return Mono.empty();
          } else {
            log.info("Database is empty, performing initial sync");
            return performSync();
          }
        })
        .subscribe(
            unused -> log.info("Application is ready to serve request"),
            error -> log.error("Failed to initialize application data", error)
        );
  }

  private Mono<Void> performSync() {
    return hotelSyncUseCase.syncHotelsFromCupid()
        .count()
        .doOnNext(count -> log.info("Successfully synced {} hotels", count))
        .doOnError(error -> log.error("Initial Data Sync Failed: {}", error.getMessage()))
        .then();
  }
}
