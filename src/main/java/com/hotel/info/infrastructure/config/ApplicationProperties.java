package com.hotel.info.infrastructure.config;

import java.util.List;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@ConfigurationProperties(prefix = "app")
@Data
@Component
public class ApplicationProperties {
  private DataSync     dataSync;
  private List<String> languages;


  @Data
  public static class DataSync {
    private boolean enableOnStartup;
    private Integer batchSize;
    private Integer retryAttempts;
  }
}
