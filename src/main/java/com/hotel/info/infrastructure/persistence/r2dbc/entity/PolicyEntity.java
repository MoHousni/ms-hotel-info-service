package com.hotel.info.infrastructure.persistence.r2dbc.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("Policy")
@Getter
@Setter
public class PolicyEntity {

  @Id
  private Long        id;
  @Transient
  private HotelEntity hotel;
  private Long        hotelId;
  @Column(value = "policy_type")
  private String      policyType;
  private String      name;
  private String      description;
  @Column(value = "child_allowed")
  private String      childAllowed;
  @Column(value = "pet_allowed")
  private String      petAllowed;
  private String      parking;
}
