package com.hotel.info.infrastructure.config;

import java.util.List;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;


@ConfigurationProperties(prefix = "hotel.info")
@Data
@Component
public class HotelProperties {
  private List<Long> ids;
}
