package com.hotel.info.infrastructure.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
@EnableConfigurationProperties(ApiProperties.class)
public class WebClientConfig {

  private final ApiProperties apiProperties;

  public WebClientConfig(ApiProperties apiProperties) {
    this.apiProperties = apiProperties;
  }
  @Bean
  @Qualifier("cupidWebClient")
  public WebClient cupidWebClient() {
    return WebClient.builder()
                    .baseUrl(apiProperties.getCupidService().getBaseUrl())
                    .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                    .defaultHeader(apiProperties.getCupidService().getApiKeyName(), apiProperties.getCupidService().getApiKeyValue())
                    .build();
  }
}
