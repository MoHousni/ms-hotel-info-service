package com.hotel.info.infrastructure.persistence.r2dbc.repository.impl;

import com.hotel.info.domain.model.entity.Hotel;
import com.hotel.info.domain.port.outbound.repository.HotelRepository;
import com.hotel.info.infrastructure.persistence.r2dbc.repository.HotelR2dbcRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.r2dbc.core.DatabaseClient.GenericExecuteSpec;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
@Slf4j
public class HotelRepositoryAdapter implements HotelRepository {

  private final HotelR2dbcRepository hotelR2dbcRepository;
  private final DatabaseClient       databaseClient;

  public HotelRepositoryAdapter(HotelR2dbcRepository hotelR2dbcRepository,
                                DatabaseClient databaseClient) {
    this.hotelR2dbcRepository = hotelR2dbcRepository;
    this.databaseClient = databaseClient;
  }

  private GenericExecuteSpec bindNullable(GenericExecuteSpec spec, String parameter, Object value) {
    if (value == null) {
      return spec.bindNull(parameter, Object.class);
    } else {
      return spec.bind(parameter, value);
    }
  }

  @Override
  public Mono<Hotel> save(Hotel hotel) {
    return upsertHotel(hotel)
        .doOnSuccess(h -> log.debug("Successfully saved/updated hotel with ID: {}", h.getHotelId()))
        .doOnError(error -> log.error("Failed to save hotel with ID: {}", hotel.getHotelId(), error));
  }

  private Mono<Hotel> upsertHotel(Hotel hotel) {
    String upsertSql = """
        INSERT INTO Hotel (
            hotel_id, cupid_id, hotel_name, main_image_th, hotel_type_id, hotel_type, 
            chain_id, chain, latitude, longitude, phone, fax, email, stars, 
            airport_code, rating, review_count, parking, group_room_min, 
            child_allowed, pets_allowed, description, markdown_description, important_info
        ) VALUES (
            :hotelId, :cupidId, :hotelName, :mainImageTh, :hotelTypeId, :hotelType,
            :chainId, :chain, :latitude, :longitude, :phone, :fax, :email, :stars,
            :airportCode, :rating, :reviewCount, :parking, :groupRoomMin,
            :childAllowed, :petsAllowed, :description, :markdownDescription, :importantInfo
        )
        ON CONFLICT (hotel_id) 
        DO UPDATE SET 
            cupid_id = EXCLUDED.cupid_id,
            hotel_name = EXCLUDED.hotel_name,
            main_image_th = EXCLUDED.main_image_th,
            hotel_type_id = EXCLUDED.hotel_type_id,
            hotel_type = EXCLUDED.hotel_type,
            chain_id = EXCLUDED.chain_id,
            chain = EXCLUDED.chain,
            latitude = EXCLUDED.latitude,
            longitude = EXCLUDED.longitude,
            phone = EXCLUDED.phone,
            fax = EXCLUDED.fax,
            email = EXCLUDED.email,
            stars = EXCLUDED.stars,
            airport_code = EXCLUDED.airport_code,
            rating = EXCLUDED.rating,
            review_count = EXCLUDED.review_count,
            parking = EXCLUDED.parking,
            group_room_min = EXCLUDED.group_room_min,
            child_allowed = EXCLUDED.child_allowed,
            pets_allowed = EXCLUDED.pets_allowed,
            description = EXCLUDED.description,
            markdown_description = EXCLUDED.markdown_description,
            important_info = EXCLUDED.important_info
        """;

    var spec = databaseClient.sql(upsertSql)
                             .bind("hotelId", hotel.getHotelId());

    // Handle nullable fields properly
    spec = bindNullable(spec, "cupidId", hotel.getCupidId());
    spec = bindNullable(spec, "hotelName", hotel.getHotelName());
    spec = bindNullable(spec, "mainImageTh", hotel.getMainImageTh());
    spec = bindNullable(spec, "hotelTypeId", hotel.getHotelTypeId());
    spec = bindNullable(spec, "hotelType", hotel.getHotelType());
    spec = bindNullable(spec, "chainId", hotel.getChainId());
    spec = bindNullable(spec, "chain", hotel.getChain());
    spec = bindNullable(spec, "latitude", hotel.getLatitude());
    spec = bindNullable(spec, "longitude", hotel.getLongitude());
    spec = bindNullable(spec, "phone", hotel.getPhone());
    spec = bindNullable(spec, "fax", hotel.getFax());
    spec = bindNullable(spec, "email", hotel.getEmail());
    spec = bindNullable(spec, "stars", hotel.getStars());
    spec = bindNullable(spec, "airportCode", hotel.getAirportCode());
    spec = bindNullable(spec, "rating", hotel.getRating());
    spec = bindNullable(spec, "reviewCount", hotel.getReviewCount());
    spec = bindNullable(spec, "parking", hotel.getParking());
    spec = bindNullable(spec, "groupRoomMin", hotel.getGroupRoomMin());
    spec = bindNullable(spec, "childAllowed", hotel.getChildAllowed());
    spec = bindNullable(spec, "petsAllowed", hotel.getPetsAllowed());
    spec = bindNullable(spec, "description", hotel.getDescription());
    spec = bindNullable(spec, "markdownDescription", hotel.getMarkdownDescription());
    spec = bindNullable(spec, "importantInfo", hotel.getImportantInfo());

    return spec.fetch()
               .rowsUpdated()
               .then(Mono.just(hotel));
  }

  @Override
  public Mono<Long> count() {
    return hotelR2dbcRepository.count();
  }

  @Override
  public Mono<Boolean> hasElement() {
    return hotelR2dbcRepository.count().hasElement();
  }
}