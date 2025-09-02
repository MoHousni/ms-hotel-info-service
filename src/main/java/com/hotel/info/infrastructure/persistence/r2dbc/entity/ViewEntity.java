package com.hotel.info.infrastructure.persistence.r2dbc.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("View")
@Data
public class ViewEntity {
  @Id
  @Column("view_id")
  private Long   viewId;  // Using external view_id as primary key
  private String     view;
}