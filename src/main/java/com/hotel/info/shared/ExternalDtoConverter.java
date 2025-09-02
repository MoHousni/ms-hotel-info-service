package com.hotel.info.infrastructure.mapper;

import com.hotel.info.domain.model.entity.Address;
import com.hotel.info.domain.model.entity.Amenity;
import com.hotel.info.domain.model.entity.Bed;
import com.hotel.info.domain.model.entity.Checkin;
import com.hotel.info.domain.model.entity.Facility;
import com.hotel.info.domain.model.entity.Hotel;
import com.hotel.info.domain.model.entity.HotelPhoto;
import com.hotel.info.domain.model.entity.Instruction;
import com.hotel.info.domain.model.entity.Policy;
import com.hotel.info.domain.model.entity.Room;
import com.hotel.info.domain.model.entity.RoomPhoto;
import com.hotel.info.domain.model.entity.View;
import com.hotel.info.infrastructure.dto.ExternalAddressDto;
import com.hotel.info.infrastructure.dto.ExternalBedTypeDto;
import com.hotel.info.infrastructure.dto.ExternalCheckinDto;
import com.hotel.info.infrastructure.dto.ExternalFacilityDto;
import com.hotel.info.infrastructure.dto.ExternalHotelDto;
import com.hotel.info.infrastructure.dto.ExternalInstructionDto;
import com.hotel.info.infrastructure.dto.ExternalPhotoDto;
import com.hotel.info.infrastructure.dto.ExternalPolicyDto;
import com.hotel.info.infrastructure.dto.ExternalRoomAmenityDto;
import com.hotel.info.infrastructure.dto.ExternalRoomDto;
import com.hotel.info.infrastructure.dto.ExternalViewDto;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

@Component
public class ExternalDtoConverter {

  public Hotel convertToHotel(ExternalHotelDto externalDto) {
    if (externalDto == null) {
      return null;
    }

    Hotel hotel = Hotel.builder()
                       .hotelId(externalDto.getHotelId())  // Use external hotel_id as primary key
                       .cupidId(externalDto.getCupidId())
                       .mainImageTh(externalDto.getMainImageTh())
                       .hotelName(externalDto.getHotelName())
                       .hotelType(externalDto.getHotelType())
                       .hotelTypeId(externalDto.getHotelTypeId())
                       .chainId(externalDto.getChainId())
                       .chain(externalDto.getChain())
                       .latitude(externalDto.getLatitude())
                       .longitude(externalDto.getLongitude())
                       .phone(externalDto.getPhone())
                       .fax(externalDto.getFax())
                       .email(externalDto.getEmail())
                       .stars(externalDto.getStars())
                       .airportCode(externalDto.getAirportCode())
                       .rating(externalDto.getRating())
                       .reviewCount(externalDto.getReviewCount())
                       .parking(externalDto.getParking())
                       .groupRoomMin(externalDto.getGroupRoomMin())
                       .childAllowed(externalDto.getChildAllowed())
                       .petsAllowed(externalDto.getPetsAllowed())
                       .description(externalDto.getDescription())
                       .markdownDescription(externalDto.getMarkdownDescription())
                       .importantInfo(externalDto.getImportantInfo())
                       .build();

    // Convert address
    if (externalDto.getAddress() != null) {
      hotel.setAddress(convertToAddress(externalDto.getAddress(), externalDto.getHotelId()));
    }

    // Convert checkin
    if (externalDto.getCheckin() != null) {
      hotel.setCheckin(convertToCheckin(externalDto.getCheckin(), externalDto.getHotelId()));
    }

    // Convert facilities
    if (!CollectionUtils.isEmpty(externalDto.getFacilities())) {
      hotel.setFacilities(convertToFacilities(externalDto.getFacilities()));
    }

    // Convert policies
    if (!CollectionUtils.isEmpty(externalDto.getPolicies())) {
      hotel.setPolicies(convertToPolicies(externalDto.getPolicies(), externalDto.getHotelId()));
    }

    // Convert rooms
    if (!CollectionUtils.isEmpty(externalDto.getRooms())) {
      hotel.setRooms(convertToRooms(externalDto.getRooms(), externalDto.getHotelId()));
    }

    // Convert hotel photos
    if (!CollectionUtils.isEmpty(externalDto.getPhotos())) {
      hotel.setPhotos(convertToHotelPhotos(externalDto.getPhotos(), externalDto.getHotelId()));
    }

    return hotel;
  }

  private Address convertToAddress(ExternalAddressDto externalDto, Long hotelId) {
    return Address.builder()
                  .hotelId(hotelId)
                  .address(externalDto.getAddress())
                  .city(externalDto.getCity())
                  .state(externalDto.getState())
                  .country(externalDto.getCountry())
                  .postalCode(externalDto.getPostalCode())
                  .build();
  }

  private Checkin convertToCheckin(ExternalCheckinDto externalDto, Long hotelId) {
    Checkin checkin = Checkin.builder()
                             .hotelId(hotelId)
                             .checkinStart(externalDto.getCheckinStart())
                             .checkinEnd(externalDto.getCheckinEnd())
                             .checkout(externalDto.getCheckout())
                             .specialInstructions(externalDto.getSpecialInstructions())
                             .build();

    // Convert instructions
    if (!CollectionUtils.isEmpty(externalDto.getInstructions())) {
      Set<Instruction> instructions = externalDto.getInstructions().stream()
                                                 .map(this::convertToInstruction)
                                                 .collect(Collectors.toSet());
      checkin.setInstructions(instructions);
    }

    return checkin;
  }

  private Instruction convertToInstruction(ExternalInstructionDto externalDto) {
    return new Instruction(externalDto.getInstructionId(), externalDto.getInstruction());
  }

  private Set<Facility> convertToFacilities(Set<ExternalFacilityDto> externalDtos) {
    return externalDtos.stream()
                       .map(dto -> new Facility(dto.getFacilityId(), dto.getName()))
                       .collect(Collectors.toSet());
  }

  private Set<Policy> convertToPolicies(Set<ExternalPolicyDto> externalDtos, Long hotelId) {
    return externalDtos.stream()
                       .map(dto -> {
                         Policy policy = new Policy();
                         policy.setHotelId(hotelId);
                         policy.setPolicyType(dto.getPolicyType());
                         policy.setName(dto.getName());
                         policy.setDescription(dto.getDescription());
                         policy.setChildAllowed(dto.getChildAllowed());
                         policy.setPetAllowed(dto.getPetAllowed());
                         policy.setParking(dto.getParking());
                         return policy;
                       })
                       .collect(Collectors.toSet());
  }

  private Set<Room> convertToRooms(Set<ExternalRoomDto> externalDtos, Long hotelId) {
    return externalDtos.stream()
                       .map(dto -> convertToRoom(dto, hotelId))
                       .collect(Collectors.toSet());
  }

  private Room convertToRoom(ExternalRoomDto externalDto, Long hotelId) {
    Room room = new Room();
    room.setRoomId(externalDto.getRoomId());  // Use external room_id as primary key
    room.setHotelId(hotelId);
    room.setRoomName(externalDto.getRoomName());
    room.setDescription(externalDto.getDescription());
    room.setRoomSizeSquare(externalDto.getRoomSizeSquare());
    room.setRoomSizeUnit(externalDto.getRoomSizeUnit());
    room.setMaxAdults(externalDto.getMaxAdults());
    room.setMaxChildren(externalDto.getMaxChildren());
    room.setMaxOccupancy(externalDto.getMaxOccupancy());
    room.setBedRelation(externalDto.getBedRelation());

    // Convert bed types
    if (!CollectionUtils.isEmpty(externalDto.getBedTypes())) {
      room.setBedTypes(convertToBeds(externalDto.getBedTypes(), externalDto.getRoomId()));
    }

    // Convert room amenities
    if (!CollectionUtils.isEmpty(externalDto.getRoomAmenities())) {
      room.setRoomAmenities(convertToAmenities(externalDto.getRoomAmenities(), externalDto.getRoomId()));
    }

    // Convert room views
    if (!CollectionUtils.isEmpty(externalDto.getViews())) {
      room.setViews(convertToViews(externalDto.getViews(), externalDto.getRoomId()));
    }

    // Convert room photos
    if (!CollectionUtils.isEmpty(externalDto.getPhotos())) {
      room.setPhotos(convertToRoomPhotos(externalDto.getPhotos(), externalDto.getRoomId()));
    }

    return room;
  }

  private Set<Bed> convertToBeds(Set<ExternalBedTypeDto> externalDtos, Long roomId) {
    return externalDtos.stream()
                       .map(dto -> {
                         Bed bed = new Bed();
                         bed.setRoomId(roomId);
                         bed.setQuantity(dto.getQuantity());
                         bed.setBedType(dto.getBedType());
                         bed.setBedSize(dto.getBedSize());
                         return bed;
                       })
                       .collect(Collectors.toSet());
  }

  private Set<Amenity> convertToAmenities(Set<ExternalRoomAmenityDto> externalDtos, Long roomId) {
    return externalDtos.stream()
                       .map(dto -> {
                         Amenity amenity = new Amenity();
                         amenity.setAmenitiesId(dto.getAmenitiesId());  // Use external amenities_id as primary key
                         amenity.setRoomId(roomId);
                         amenity.setName(dto.getName());
                         amenity.setSort(dto.getSort());
                         return amenity;
                       })
                       .collect(Collectors.toSet());
  }

  private Set<View> convertToViews(Set<ExternalViewDto> externalDtos, Long roomId) {
    return externalDtos.stream()
                       .map(dto -> {
                         View view = new View();
                         view.setViewId(dto.getViewId());  // Use external view_id as primary key
                         view.setRoomId(roomId);
                         view.setView(dto.getView());
                         return view;
                       })
                       .collect(Collectors.toSet());
  }

  private Set<HotelPhoto> convertToHotelPhotos(Set<ExternalPhotoDto> externalDtos, Long hotelId) {
    return externalDtos.stream()
                       .map(dto -> HotelPhoto.hotelPhotoBuilder()
                                             .hotelId(hotelId)
                                             .url(dto.getUrl())
                                             .hdUrl(dto.getHdUrl())
                                             .imageDescription(dto.getImageDescription())
                                             .firstImageClass(dto.getFirstImageClass())
                                             .secondImageClass(dto.getSecondImageClass())
                                             .mainPhoto(dto.isMainPhoto())
                                             .score(dto.getScore())
                                             .classId(dto.getClassId())
                                             .classOrder(dto.getClassOrder())
                                             .build())
                       .collect(Collectors.toSet());
  }

  private Set<RoomPhoto> convertToRoomPhotos(Set<ExternalPhotoDto> externalDtos, Long roomId) {
    return externalDtos.stream()
                       .map(dto -> RoomPhoto.roomPhotoBuilder()
                                            .roomId(roomId)
                                            .url(dto.getUrl())
                                            .hdUrl(dto.getHdUrl())
                                            .imageDescription(dto.getImageDescription())
                                            .firstImageClass(dto.getFirstImageClass())
                                            .secondImageClass(dto.getSecondImageClass())
                                            .mainPhoto(dto.isMainPhoto())
                                            .score(dto.getScore())
                                            .classId(dto.getClassId())
                                            .classOrder(dto.getClassOrder())
                                            .build())
                       .collect(Collectors.toSet());
  }
}