package com.hotel.info.application.usecase;

import com.hotel.info.domain.model.entity.Address;
import com.hotel.info.domain.model.entity.Amenity;
import com.hotel.info.domain.model.entity.Bed;
import com.hotel.info.domain.model.entity.Checkin;
import com.hotel.info.domain.model.entity.Facility;
import com.hotel.info.domain.model.entity.Hotel;
import com.hotel.info.domain.model.entity.HotelFacility;
import com.hotel.info.domain.model.entity.HotelPhoto;
import com.hotel.info.domain.model.entity.HotelTranslation;
import com.hotel.info.domain.model.entity.Policy;
import com.hotel.info.domain.model.entity.Room;
import com.hotel.info.domain.model.entity.RoomAmenity;
import com.hotel.info.domain.model.entity.RoomPhoto;
import com.hotel.info.domain.model.entity.RoomView;
import com.hotel.info.domain.model.entity.View;
import com.hotel.info.domain.port.outbound.repository.AddressRepository;
import com.hotel.info.domain.port.outbound.repository.AmenityRepository;
import com.hotel.info.domain.port.outbound.repository.BedRepository;
import com.hotel.info.domain.port.outbound.repository.CheckinRepository;
import com.hotel.info.domain.port.outbound.repository.FacilityRepository;
import com.hotel.info.domain.port.outbound.repository.HotelFacilityRepository;
import com.hotel.info.domain.port.outbound.repository.HotelPhotoRepository;
import com.hotel.info.domain.port.outbound.repository.HotelRepository;
import com.hotel.info.domain.port.outbound.repository.HotelTranslationRepository;
import com.hotel.info.domain.port.outbound.repository.PolicyRepository;
import com.hotel.info.domain.port.outbound.repository.RoomAmenityRepository;
import com.hotel.info.domain.port.outbound.repository.RoomPhotoRepository;
import com.hotel.info.domain.port.outbound.repository.RoomRepository;
import com.hotel.info.domain.port.outbound.repository.RoomViewRepository;
import com.hotel.info.domain.port.outbound.repository.ViewRepository;
import com.hotel.info.domain.port.outbound.service.CupidServiceClient;
import com.hotel.info.domain.port.outbound.service.HotelSyncUseCase;
import com.hotel.info.infrastructure.config.ApplicationProperties;
import com.hotel.info.infrastructure.config.HotelProperties;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeoutException;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.reactive.TransactionalOperator;
import org.springframework.util.CollectionUtils;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;
import reactor.util.retry.Retry;

@Service
@Slf4j
public class HotelSyncUseCaseImpl implements HotelSyncUseCase {

  private final HotelProperties hotelProperties;
  private final HotelRepository hotelRepository;
  private final CupidServiceClient cupidServiceClient;
  private final ApplicationProperties applicationProperties;
  private final HotelTranslationRepository hotelTranslationRepository;
  private final AddressRepository addressRepository;
  private final AmenityRepository amenityRepository;
  private final BedRepository bedRepository;
  private final CheckinRepository checkinRepository;
  private final FacilityRepository facilityRepository;
  private final HotelFacilityRepository hotelFacilityRepository;
  private final HotelPhotoRepository hotelPhotoRepository;
  private final PolicyRepository policyRepository;
  private final RoomPhotoRepository roomPhotoRepository;
  private final RoomRepository roomRepository;
  private final ViewRepository viewRepository;
  private final TransactionalOperator transactionalOperator;
  private final RoomViewRepository roomViewRepository;
  private final RoomAmenityRepository roomAmenityRepository;

  public HotelSyncUseCaseImpl(HotelProperties hotelProperties, HotelRepository hotelRepository,
                              CupidServiceClient cupidServiceClient, ApplicationProperties applicationProperties,
                              HotelTranslationRepository hotelTranslationRepository, AddressRepository addressRepository,
                              AmenityRepository amenityRepository, BedRepository bedRepository,
                              CheckinRepository checkinRepository, FacilityRepository facilityRepository,
                              HotelFacilityRepository hotelFacilityRepository, HotelPhotoRepository hotelPhotoRepository,
                              PolicyRepository policyRepository, RoomPhotoRepository roomPhotoRepository,
                              RoomRepository roomRepository, ViewRepository viewRepository,
                              TransactionalOperator transactionalOperator, RoomViewRepository roomViewRepository, RoomAmenityRepository roomAmenityRepository
  ) {
    this.hotelProperties = hotelProperties;
    this.hotelRepository = hotelRepository;
    this.cupidServiceClient = cupidServiceClient;
    this.applicationProperties = applicationProperties;
    this.hotelTranslationRepository = hotelTranslationRepository;
    this.addressRepository = addressRepository;
    this.amenityRepository = amenityRepository;
    this.bedRepository = bedRepository;
    this.checkinRepository = checkinRepository;
    this.facilityRepository = facilityRepository;
    this.hotelFacilityRepository = hotelFacilityRepository;
    this.hotelPhotoRepository = hotelPhotoRepository;
    this.policyRepository = policyRepository;
    this.roomPhotoRepository = roomPhotoRepository;
    this.roomRepository = roomRepository;
    this.viewRepository = viewRepository;
    this.transactionalOperator = transactionalOperator;
    this.roomViewRepository = roomViewRepository;
    this.roomAmenityRepository = roomAmenityRepository;
  }

  @Override
  public Flux<Hotel> syncHotelsFromCupid() {
    log.info("Starting batch sync of predefined hotel's ids from cupid");
    return cupidServiceClient.retrieveHotelByIds(hotelProperties.getIds())
                             .buffer(applicationProperties.getDataSync().getBatchSize())
                             .flatMap(this::processBatch)
                             .collectList()
                             .flatMapMany(hotels -> getHotelTranslation(hotels)
                                 .thenMany(Flux.fromIterable(hotels))
                             )
                             .doOnComplete(() -> log.info("Batch complete"))
                             .onErrorResume(this::handleSyncError);
  }

  private Flux<Hotel> handleSyncError(Throwable throwable) {
    log.error("Sync error occurred: {}", throwable.getMessage(), throwable);
    return Flux.error(throwable);
  }

  private Flux<Hotel> processBatch(List<Hotel> hotels) {
    return saveAllSharedResources(hotels)
        .thenMany(Flux.fromIterable(hotels)
                      .flatMap(this::createOrUpdateHotelPropertiesSafely)
                      .retryWhen(Retry.backoff(applicationProperties.getDataSync().getRetryAttempts(), Duration.ofSeconds(2))
                                      .filter(this::isRetryableError)));
  }

  private boolean isRetryableError(Throwable throwable) {
    return throwable.getMessage() != null &&
        (throwable.getMessage().contains("deadlock") ||
             throwable.getMessage().contains("connection") ||
             throwable.getMessage().contains("timeout") ||
             throwable.getMessage().contains("current transaction is aborted"));
  }

  /**
   * Save all shared resources (facilities, amenities, views) first to avoid foreign key violations
   */
  private Mono<Void> saveAllSharedResources(List<Hotel> hotels) {
    return Mono.when(
        saveAllUniqueFacilities(hotels),
        saveAllUniqueAmenitiesAndViews(hotels)
    ).doOnSuccess(unused -> log.info("Successfully pre-saved all shared resources"));
  }

  private Mono<Void> saveAllUniqueFacilities(List<Hotel> hotels) {
    Set<Facility> allFacilities = hotels.stream()
                                        .filter(hotel -> hotel.getFacilities() != null)
                                        .flatMap(hotel -> hotel.getFacilities().stream())
                                        .collect(Collectors.toSet());

    if (allFacilities.isEmpty()) {
      return Mono.empty();
    }

    log.info("Pre-saving unique facilities");

    return Flux.fromIterable(allFacilities)
               .flatMap(facility -> facilityRepository.save(facility)
                                                        .onErrorResume(error -> {
                                                          log.debug("Facility {} already exists or error occurred: {}", facility.getFacilityId(), error.getMessage());
                                                          return Mono.just(facility);
                                                        }))
               .then()
               .doOnSuccess(unused -> log.info("Successfully pre-saved all facilities"));
  }

  private Mono<Void> saveAllUniqueAmenitiesAndViews(List<Hotel> hotels) {
    // Extract all unique amenities and views from all rooms
    Set<Amenity> allAmenities = hotels.stream()
                                      .filter(hotel -> hotel.getRooms() != null)
                                      .flatMap(hotel -> hotel.getRooms().stream())
                                      .filter(room -> room.getRoomAmenities() != null)
                                      .flatMap(room -> room.getRoomAmenities().stream())
                                      .collect(Collectors.toSet());

    Set<View> allViews = hotels.stream()
                               .filter(hotel -> hotel.getRooms() != null)
                               .flatMap(hotel -> hotel.getRooms().stream())
                               .filter(room -> room.getViews() != null)
                               .flatMap(room -> room.getViews().stream())
                               .collect(Collectors.toSet());

    log.info("Pre-saving unique amenities and views");

    return Mono.when(
        Flux.fromIterable(allAmenities)
            .flatMap(amenity -> amenityRepository.save(amenity)
                                                   .onErrorResume(error -> {
                                                     log.debug("Amenity {} already exists: {}", amenity.getAmenitiesId(), error.getMessage());
                                                     return Mono.just(amenity);
                                                   }))
            .then(),
        Flux.fromIterable(allViews)
            .flatMap(view -> viewRepository.save(view)
                                             .onErrorResume(error -> {
                                               log.debug("View {} already exists: {}", view.getViewId(), error.getMessage());
                                               return Mono.just(view);
                                             }))
            .then()
    ).then();
  }

  /**
   * Create or update hotel properties with improved error handling
   */
  private Mono<Hotel> createOrUpdateHotelPropertiesSafely(Hotel hotel) {
    return createOrUpdateHotelProperties(hotel)
        .onErrorResume(error -> {
          log.error("Failed to process hotel {}: {}", hotel.getHotelId(), error.getMessage());
          // Try to save hotel basic info only as fallback
          return saveFallbackHotelData(hotel, error);
        });
  }

  private Mono<Hotel> createOrUpdateHotelProperties(Hotel hotel) {
    // Use separate smaller transactions to avoid large transaction failures
    return hotelRepository.save(hotel)
                          .flatMap(savedHotel ->
                                       // Save related entities in separate transactions
                                       Mono.when(
                                           saveHotelRelatedDataSafely(savedHotel),
                                           saveRoomsSafely(savedHotel)
                                       ).then(Mono.just(savedHotel))
                          );
  }

  private Mono<Void> saveHotelRelatedDataSafely(Hotel hotel) {
    return transactionalOperator.transactional(
        Mono.when(
            saveAddress(hotel).onErrorResume(this::logAndIgnore),
            saveCheckin(hotel).onErrorResume(this::logAndIgnore),
            saveHotelPhotos(hotel).onErrorResume(this::logAndIgnore),
            saveHotelFacilityAssociationsSafely(hotel).onErrorResume(this::logAndIgnore),
            savePolicies(hotel).onErrorResume(this::logAndIgnore)
        )
    );
  }

  private Mono<Void> logAndIgnore(Throwable error) {
    log.warn("Non-critical error occurred, continuing: {}", error.getMessage());
    return Mono.empty();
  }

  private Mono<Hotel> saveFallbackHotelData(Hotel hotel, Throwable originalError) {
    log.warn("Attempting fallback save for hotel {} due to error: {}", hotel.getHotelId(), originalError.getMessage());

    return hotelRepository.save(hotel)
                          .doOnSuccess(saved -> log.info("Successfully saved hotel {} in fallback mode", saved.getHotelId()))
                          .onErrorResume(fallbackError -> {
                            log.error("Even fallback failed for hotel {}: {}", hotel.getHotelId(), fallbackError.getMessage());
                            return Mono.just(hotel); // Return original hotel to continue processing
                          });
  }

  private Mono<Void> saveAddress(Hotel hotel) {
    if (hotel.getAddress() == null) {
      return Mono.empty();
    }

    Address address = hotel.getAddress();
    address.setHotelId(hotel.getHotelId());

    return addressRepository.save(address)
                            .doOnSuccess(saved -> log.debug("Address saved for hotel ID: {}", hotel.getHotelId()))
                            .then();
  }

  private Mono<Void> saveCheckin(Hotel hotel) {
    if (hotel.getCheckin() == null) {
      return Mono.empty();
    }

    Checkin checkin = hotel.getCheckin();
    checkin.setHotelId(hotel.getHotelId());

    return checkinRepository.save(checkin)
                            .doOnSuccess(saved -> log.debug("Check-in info saved for hotel ID: {}", hotel.getHotelId()))
                            .then();
  }

  /**
   * Save hotel-facility associations with better error handling
   */
  private Mono<Void> saveHotelFacilityAssociationsSafely(Hotel hotel) {
    Set<Facility> facilities = hotel.getFacilities();
    if (CollectionUtils.isEmpty(facilities)) {
      return Mono.empty();
    }

    // Only create associations for facilities that should already exist
    Set<HotelFacility> hotelFacilities = facilities.stream()
                                                   .map(facility -> new HotelFacility(hotel.getHotelId(), facility.getFacilityId()))
                                                   .collect(Collectors.toSet());

    return Flux.fromIterable(hotelFacilities)
               .flatMap(hf -> hotelFacilityRepository.save(hf)
                                                       .onErrorResume(error -> {
                                                         log.warn("Failed to create hotel-facility association for hotel {} and facility {}: {}",
                                                                  hf.getHotelId(), hf.getFacilityId(), error.getMessage());
                                                         return Mono.just(hf); // Continue processing other associations
                                                       }))
               .count()
               .doOnSuccess(count -> log.debug("Saved {} facility associations for hotel ID: {}", count, hotel.getHotelId()))
               .then();
  }

  private Mono<Void> saveRoomViewAssociationsSafely(Room room) {
    Set<View> views = room.getViews();
    if (CollectionUtils.isEmpty(views)) {
      return Mono.empty();
    }

    // Only create associations for facilities that should already exist
    Set<RoomView> roomViews = views.stream()
                                              .map(view -> new RoomView(view.getViewId(), room.getRoomId()))
                                              .collect(Collectors.toSet());

    return Flux.fromIterable(roomViews)
               .flatMap(rv -> roomViewRepository.save(rv)
                                                       .onErrorResume(error -> {
                                                         log.warn("Failed to create room-view association for room {} and view {}: {}",
                                                                  rv.getRoomId(), rv.getViewId(), error.getMessage());
                                                         return Mono.just(rv); // Continue processing other associations
                                                       }))
               .count()
               .doOnSuccess(count -> log.debug("Saved {} view associations for room ID: {}", count, room.getRoomId()))
               .then();
  }


  private Mono<Void> saveRoomAmenityAssociationsSafely(Room room) {
    Set<Amenity> amenities = room.getRoomAmenities();
    if (CollectionUtils.isEmpty(amenities)) {
      return Mono.empty();
    }

    // Only create associations for facilities that should already exist
    Set<RoomAmenity> roomAmenities = amenities.stream()
                                          .map(amenity -> new RoomAmenity(amenity.getAmenitiesId(), room.getRoomId()))
                                          .collect(Collectors.toSet());

    return Flux.fromIterable(roomAmenities)
               .flatMap(ra -> roomAmenityRepository.save(ra)
                                                  .onErrorResume(error -> {
                                                    log.warn("Failed to create room-amenity association for room {} and amenity {}: {}",
                                                             ra.getRoomId(), ra.getAmenitiesId(), error.getMessage());
                                                    return Mono.just(ra); // Continue processing other associations
                                                  }))
               .count()
               .doOnSuccess(count -> log.debug("Saved {} amenity associations for room ID: {}", count, room.getRoomId()))
               .then();
  }

  private Mono<Void> saveHotelPhotos(Hotel hotel) {
    Set<HotelPhoto> photos = hotel.getPhotos();
    if (CollectionUtils.isEmpty(photos)) {
      return Mono.empty();
    }

    photos.forEach(photo -> photo.setHotelId(hotel.getHotelId()));

    return hotelPhotoRepository.saveAll(photos)
                               .count()
                               .doOnSuccess(count -> log.debug("Saved {} photos for hotel ID: {}", count, hotel.getHotelId()))
                               .then();
  }

  private Mono<Void> savePolicies(Hotel hotel) {
    Set<Policy> policies = hotel.getPolicies();
    if (CollectionUtils.isEmpty(policies)) {
      return Mono.empty();
    }

    policies.forEach(policy -> policy.setHotelId(hotel.getHotelId()));

    return policyRepository.saveAll(policies)
                           .count()
                           .doOnSuccess(count -> log.debug("Saved {} policies for hotel ID: {}", count, hotel.getHotelId()))
                           .then();
  }

  private Mono<Hotel> saveRoomsSafely(Hotel hotel) {
    Set<Room> rooms = hotel.getRooms();
    if (CollectionUtils.isEmpty(rooms)) {
      return Mono.just(hotel);
    }

    rooms.forEach(room -> room.setHotelId(hotel.getHotelId()));

    return createOrUpdateRoomsProperties(rooms)
        .count()
        .doOnSuccess(count -> log.debug("Saved {} rooms for hotel ID: {}", count, hotel.getHotelId()))
        .then(Mono.just(hotel));
  }

  private Flux<Room> createOrUpdateRoomsProperties(Set<Room> rooms) {
    return Flux.fromIterable(rooms)
               .flatMap(room -> roomRepository.save(room)
                                                .flatMap(this::saveAllRoomPropertiesSafely)
                                                .onErrorResume(error -> {
                                                  log.warn("Failed to save room properties for room {}: {}", room.getRoomId(), error.getMessage());
                                                  return Mono.just(room); // Continue with other rooms
                                                }));
  }

  private Mono<Room> saveAllRoomPropertiesSafely(Room savedRoom) {
    return transactionalOperator.transactional(
        Mono.when(
            saveBeds(savedRoom).onErrorResume(this::logAndIgnore),
            saveRoomPhotos(savedRoom).onErrorResume(this::logAndIgnore),
            saveRoomViewAssociationsSafely(savedRoom).onErrorResume(this::logAndIgnore),
            saveRoomAmenityAssociationsSafely(savedRoom).onErrorResume(this::logAndIgnore)
        ).then(Mono.just(savedRoom))
    );
  }

  private Mono<Void> saveBeds(Room room) {
    Set<Bed> beds = room.getBedTypes();
    if (CollectionUtils.isEmpty(beds)) {
      return Mono.empty();
    }

    beds.forEach(bed -> bed.setRoomId(room.getRoomId()));

    return bedRepository.saveAll(beds)
                        .count()
                        .doOnSuccess(count -> log.debug("Saved {} beds for room ID: {}", count, room.getRoomId()))
                        .then();
  }

  private Mono<Void> saveRoomPhotos(Room room) {
    Set<RoomPhoto> photos = room.getPhotos();
    if (CollectionUtils.isEmpty(photos)) {
      return Mono.empty();
    }

    photos.forEach(photo -> photo.setRoomId(room.getRoomId()));

    return roomPhotoRepository.saveAll(photos)
                              .count()
                              .doOnSuccess(count -> log.debug("Saved {} photos for room ID: {}", count, room.getRoomId()))
                              .then();
  }

  private Flux<HotelTranslation> getHotelTranslation(List<Hotel> hotels) {
    return Flux.fromIterable(hotels)
               .parallel()
               .runOn(Schedulers.parallel())
               .flatMap(this::processHotelTranslations)
               .sequential();
  }

  private Mono<HotelTranslation> createOrUpdateHotelTranslation(HotelTranslation hotelTranslation) {
    return hotelTranslationRepository.save(hotelTranslation);
  }

  private Flux<HotelTranslation> processHotelTranslations(Hotel hotel) {
    return Flux.fromIterable(applicationProperties.getLanguages())
               .flatMap(lang -> fetchAndSaveTranslation(hotel, lang)
                   .doOnSubscribe(sub -> log.debug("Fetching translation for hotel {} in language {}", hotel.getHotelId(), lang))
                   .onErrorResume(error -> {
                     log.error("Failed to fetch translation for hotel {} in language {}: {}", hotel.getHotelId(), lang, error);
                     return Mono.empty();
                   })
               )
               .timeout(Duration.ofSeconds(30))
               .retryWhen(Retry.backoff(2, Duration.ofSeconds(1))
                               .filter(throwable -> throwable instanceof TimeoutException));
  }

  private Mono<HotelTranslation> fetchAndSaveTranslation(Hotel hotel, String lang) {
    return cupidServiceClient.retrieveTranslation(hotel.getHotelId(), lang)
                             .map(translatedData -> new HotelTranslation(hotel.getHotelId(), lang, translatedData, Instant.now(), Instant.now()))
                             .flatMap(this::createOrUpdateHotelTranslation).cache();
  }
}