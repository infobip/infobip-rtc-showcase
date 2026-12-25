package com.infobip.rtc.showcase.token.infobip;

import com.infobip.rtc.showcase.token.TokenResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class TokenService {

    private final String infobipTokenUrl;
    private final RestClient restClient;

    private int counter = 0;

    public TokenService(
            @Value("https://${infobip.api-host}${infobip.rtc-token-path}") String infobipTokenUrl,
            @Value("${infobip.api-key}") String infobipApiKey) {
        this.infobipTokenUrl = infobipTokenUrl;
        restClient = RestClient.builder()
                .defaultHeader(HttpHeaders.AUTHORIZATION, "App " + infobipApiKey)
                .build();
    }

    public TokenResponse nextToken(String identity) {
        if (identity == null) {
            identity = nextIdentity();
        }
        TokenResponse response = restClient.post()
                .uri(infobipTokenUrl)
                .body(new TokenRequest(identity))
                .retrieve()
                .body(TokenResponse.class);
        response.setIdentity(identity);
        return response;
    }

    public TokenResponse nextToken() {
        return nextToken(null);
    }

    private String nextIdentity() {
        return String.format("user%d", counter++);
    }
}