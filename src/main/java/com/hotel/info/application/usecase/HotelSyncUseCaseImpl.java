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
import com.hotel.info.domain.model.entity.RoomPhoto;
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
import com.hotel.info.domain.port.outbound.repository.RoomPhotoRepository;
import com.hotel.info.domain.port.outbound.repository.RoomRepository;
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

  public HotelSyncUseCaseImpl(HotelProperties hotelProperties, HotelRepository hotelRepository, CupidServiceClient cupidServiceClient, ApplicationProperties applicationProperties, HotelTranslationRepository hotelTranslationRepository, AddressRepository addressRepository, AmenityRepository amenityRepository, BedRepository bedRepository, CheckinRepository checkinRepository, FacilityRepository facilityRepository, HotelFacilityRepository hotelFacilityRepository, HotelPhotoRepository hotelPhotoRepository, PolicyRepository policyRepository,
                              RoomPhotoRepository roomPhotoRepository, RoomRepository roomRepository, ViewRepository viewRepository, TransactionalOperator transactionalOperator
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
    log.error(throwable.getMessage(), throwable);
    return Flux.error(throwable);
  }

  private Flux<Hotel> processBatch(List<Hotel> hotels) {
    return Flux.fromIterable(hotels)
        .flatMap(this::createOrUpdateHotelProperties)
        .retryWhen(Retry.backoff(applicationProperties.getDataSync().getRetryAttempts(), Duration.ofSeconds(1)));
  }

  private Mono<Hotel> createOrUpdateHotelProperties(Hotel hotel) {
    return transactionalOperator.transactional(
        hotelRepository.save(hotel)
            .flatMap(savedHotel -> Mono.when(saveAddress(savedHotel),
                        saveCheckin(savedHotel),
                        saveHotelPhotos(savedHotel),
                        saveFacilities(savedHotel),
                        savePolicies(savedHotel)).then(
                        saveRooms(savedHotel)).then(Mono.just(savedHotel))
            )
    );
  }

  private Mono<Void> saveAddress(Hotel hotel) {
    if (hotel.getAddress() == null) {
      return Mono.empty();
    }

    Address address = hotel.getAddress();
    address.setHotelId(hotel.getId());

    return addressRepository.save(address)
                            .doOnSuccess(saved -> log.debug("Address saved for hotel ID: {}", hotel.getId()))
                            .then();
  }

  private Mono<Void> saveCheckin(Hotel hotel) {
    if (hotel.getCheckin() == null) {
      return Mono.empty();
    }

    Checkin checkin = hotel.getCheckin();
    checkin.setHotelId(hotel.getId());

    return checkinRepository.save(checkin)
                            .doOnSuccess(saved -> log.debug("Check-in info saved for hotel ID: {}", hotel.getId()))
                            .then();
  }


  private Mono<Void> saveFacilities(Hotel hotel) {
    Set<Facility> facilities = hotel.getFacilities();
    if (CollectionUtils.isEmpty(facilities)) {
      return Mono.empty();
    }

    return facilityRepository.saveAll(facilities)
                             .collectList()
                             .flatMap(savedFacilities -> saveHotelFacilityAssociations(savedFacilities, hotel.getId()))
                             .doOnSuccess(count -> log.debug("Saved {} facilities for hotel ID: {}", count, hotel.getId()))
                             .then();
  }

  private Mono<Long> saveHotelFacilityAssociations(List<Facility> facilities, Long hotelId) {
    Set<HotelFacility> hotelFacilities = facilities.stream()
                                                    .map(facility -> new HotelFacility(hotelId, facility.getId()))
                                                    .collect(Collectors.toSet());

    return hotelFacilityRepository.saveAll(hotelFacilities)
                                  .count();
  }

  private Mono<Void> saveHotelPhotos(Hotel hotel) {
    Set<HotelPhoto> photos = hotel.getPhotos();
    if (CollectionUtils.isEmpty(photos)) {
      return Mono.empty();
    }

    photos.forEach(photo -> photo.setHotelId(hotel.getId()));

    return hotelPhotoRepository.saveAll(photos)
                               .count()
                               .doOnSuccess(count -> log.debug("Saved {} photos for hotel ID: {}", count, hotel.getId()))
                               .then();
  }

  private Mono<Void> savePolicies(Hotel hotel) {
    Set<Policy> policies = hotel.getPolicies();
    if (CollectionUtils.isEmpty(policies)) {
      return Mono.empty();
    }

    policies.forEach(policy -> policy.setHotelId(hotel.getId()));

    return policyRepository.saveAll(policies)
                           .count()
                           .doOnSuccess(count -> log.debug("Saved {} policies for hotel ID: {}", count, hotel.getId()))
                           .then();
  }

  private Mono<Hotel> saveRooms(Hotel hotel) {
    Set<Room> rooms = hotel.getRooms();
    if (CollectionUtils.isEmpty(rooms)) {
      return Mono.just(hotel);
    }

    rooms.forEach(room -> room.setHotelId(hotel.getId()));

    return createOrUpdateRoomsProperties(rooms)
        .count()
        .doOnSuccess(count -> log.debug("Saved {} rooms for hotel ID: {}", count, hotel.getId()))
        .then(Mono.just(hotel));
  }
  private Flux<Room> createOrUpdateRoomsProperties(Set<Room> rooms) {
    return roomRepository.saveAll(rooms)
                         .flatMap(this::saveAllRoomProperties,
                                  Runtime.getRuntime().availableProcessors()) // Control concurrency
                         .onErrorContinue((error, room) ->
                                              log.error("Error processing room {}: {}", room, error.getMessage()));
  }

  /**
   * Saves all room properties in parallel for better performance.
   */
  private Mono<Room> saveAllRoomProperties(Room savedRoom) {
    return Mono.when(
                   saveBeds(savedRoom),
                   saveRoomAmenities(savedRoom),
                   saveRoomPhotos(savedRoom),
                   saveRoomViews(savedRoom)
               )
               .then(Mono.just(savedRoom));
  }

  private Mono<Void> saveBeds(Room room) {
    Set<Bed> beds = room.getBedTypes();
    if (CollectionUtils.isEmpty(beds)) {
      return Mono.empty();
    }

    beds.forEach(bed -> bed.setRoomId(room.getId()));

    return bedRepository.saveAll(beds)
                        .count()
                        .doOnSuccess(count -> log.debug("Saved {} beds for room ID: {}", count, room.getId()))
                        .then();
  }

  private Mono<Void> saveRoomAmenities(Room room) {
    Set<Amenity> amenities = room.getRoomAmenities();
    if (CollectionUtils.isEmpty(amenities)) {
      return Mono.empty();
    }

    amenities.forEach(amenity -> amenity.setRoomId(room.getId()));

    return amenityRepository.saveAll(amenities)
                            .count()
                            .doOnSuccess(count -> log.debug("Saved {} amenities for room ID: {}", count, room.getId()))
                            .then();
  }

  private Mono<Void> saveRoomPhotos(Room room) {
    Set<RoomPhoto> photos = room.getPhotos();
    if (CollectionUtils.isEmpty(photos)) {
      return Mono.empty();
    }

    photos.forEach(photo -> photo.setRoomId(room.getId()));

    return roomPhotoRepository.saveAll(photos)
                              .count()
                              .doOnSuccess(count -> log.debug("Saved {} photos for room ID: {}", count, room.getId()))
                              .then();
  }

  private Mono<Void> saveRoomViews(Room room) {
    Set<View> views = room.getViews();
    if (CollectionUtils.isEmpty(views)) {
      return Mono.empty();
    }

    views.forEach(view -> view.setRoomId(room.getId()));

    return viewRepository.saveAll(views)
                         .count()
                         .doOnSuccess(count -> log.debug("Saved {} views for room ID: {}", count, room.getRoomId()))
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
