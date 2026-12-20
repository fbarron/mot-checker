package com.fbarron.mot_checker.dvsa;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "dvsa")
public record DvsaProperties(String clientId, String clientSecret, String apiKey, String tokenUrl, String scope,
                             String apiUrl, boolean demoMode) {
    public DvsaProperties {
        if (!demoMode) {
            requireSet(clientId, "DVSA_CLIENT_ID");
            requireSet(clientSecret, "DVSA_CLIENT_SECRET");
            requireSet(apiKey, "DVSA_API_KEY");
            requireSet(tokenUrl, "DVSA_TOKEN_URL");
        }
    }

    private static void requireSet(String value, String envName) {
        if (value == null || value.isBlank()) {
            throw new IllegalStateException(envName + " is not set. Set it, or set DVSA_DEMO_MODE=true to use the demo data only");
        }
    }
}
