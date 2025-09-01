package com.hotel.info.infrastructure.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Set;
import lombok.Data;

@Data
public class ExternalHotelDto {

  @JsonProperty("hotel_id")
  private Long                     hotelId;
  @JsonProperty("cupid_id")
  private Long                     cupidId;
  @JsonProperty("main_image_th")
  private String                   mainImageTh;
  @JsonProperty("hotel_name")
  private String                   hotelName;
  @JsonProperty("hotel_type")
  private String                   hotelType;
  @JsonProperty("hotel_type_id")
  private Long                     hotelTypeId;
  private String                   chain;
  @JsonProperty("chain_id")
  private Long                     chainId;
  private Double                   latitude;
  private Double                   longitude;
  private String                   phone;
  private String                   fax;
  private String                   email;
  private ExternalAddressDto       address;
  private Integer                  stars;
  @JsonProperty("airport_code")
  private String                   airportCode;
  private Float                    rating;
  @JsonProperty("review_count")
  private Long                     reviewCount;
  private ExternalCheckinDto       checkin;
  private String                   parking;
  @JsonProperty("group_room_min")
  private Integer                  groupRoomMin;
  @JsonProperty("child_allowed")
  private Boolean                  childAllowed;
  @JsonProperty("pets_allowed")
  private Boolean                  petsAllowed;
  private Set<ExternalPhotoDto>    photos;
  private String                   description;
  @JsonProperty("markdown_description")
  private String                   markdownDescription;
  @JsonProperty("important_info")
  private String                   importantInfo;
  private Set<ExternalFacilityDto> facilities;
  private Set<ExternalPolicyDto>   policies;
  private Set<ExternalRoomDto>     rooms;
  private Set<ExternalReviewDto>   reviews;

}
