package com.fbarron.mot_checker.dvsa;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "dvsa")
public record DvsaProperties(String clientId, String clientSecret, String apiKey, String tokenUrl, String scope, String apiUrl) {
}
