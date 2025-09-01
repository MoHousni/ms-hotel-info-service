package com.hotel.info.infrastructure.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@ConfigurationProperties(prefix = "api.services")
@Data
@Component
public class ApiProperties {
  private ServiceConfiguration cupidService;

  @Data
  public static class ServiceConfiguration {
    private String baseUrl;
    private String apiKeyName;
    private String apiKeyValue;
  }
}
