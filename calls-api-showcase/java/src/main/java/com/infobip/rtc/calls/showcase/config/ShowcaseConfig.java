package com.infobip.rtc.calls.showcase.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.web.client.RestClient;

@Configuration
public class ShowcaseConfig {

    @Bean
    public RestClient restClient(@Value("${infobip.api-host}") String apiHost,
                                 @Value("${infobip.api-key}") String apiKey) {
        return RestClient.builder()
                .baseUrl("https://" + apiHost)
                .defaultHeader(HttpHeaders.AUTHORIZATION, "App " + apiKey)
                .build();
    }
}
