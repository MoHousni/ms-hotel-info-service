package com.hotel.info.infrastructure.persistence.r2dbc.entity;

import com.hotel.info.infrastructure.dto.ExternalFacilityDto;
import com.hotel.info.infrastructure.dto.ExternalRoomDto;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("Hotel")
@Getter
@Setter
public class HotelEntity {

  @Id
  @Column(value = "hotel_id")
  private Long                     hotelId;  // Using external hotel_id as primary key
  @Column(value = "cupid_id")
  private Long                     cupidId;
  @Column("hotel_name")
  private String                   hotelName;
  @Column("main_image_th")
  private String                   mainImageTh;
  @Column("hotel_type_id")
  private Long                     hotelTypeId;
  @Column("hotel_type")
  private String                   hotelType;
  @Column("chain_id")
  private Integer                  chainId;
  @Column("chain")
  private String                   chain;
  private Double                   latitude;
  private Double                   longitude;
  private String                   phone;
  private String                   fax;
  private String                   email;
  @Transient
  private AddressEntity            address;
  private Integer                  stars;
  @Column(value = "airport_code")
  private String                   airportCode;
  private Float                    rating;
  @Column(value = "review_count")
  private Long                     reviewCount;
  @Transient
  private CheckinEntity            checkin;
  private String                   parking;
  private Integer                  groupRoomMin;
  private Boolean                  childAllowed;
  private Boolean                  petsAllowed;
  private String                   description;
  @Column(value = "markdown_description")
  private String                   markdownDescription;
  @Column(value = "important_info")
  private String                   importantInfo;
  @Transient
  private Set<PolicyEntity>        policies;
  @Transient
  private Set<ExternalFacilityDto> facilities;
  @Transient
  private Set<ExternalRoomDto>     rooms;
  @Transient
  private Set<HotelPhotoEntity>    photos;

}