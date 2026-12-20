package com.fbarron.mot_checker.dvsa;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import java.util.Optional;

@Component
public class DvsaClient {

    private final DvsaProperties props;
    private final RestClient restClient = RestClient.create();

    public DvsaClient(DvsaProperties props) {
        this.props = props;
    }

    TokenResponse fetchToken() {
        MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("grant_type", "client_credentials");
        form.add("client_id", props.clientId());
        form.add("client_secret", props.clientSecret());
        form.add("scope", props.scope());

        return restClient.post()
                .uri(props.tokenUrl())
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .body(form)
                .retrieve()
                .body(TokenResponse.class);
    }

    public Optional<DvsaVehicle> findVehicle(String reg) {
        TokenResponse token = fetchToken();   // a new token for each lookup, FIX: later

        try {
            DvsaVehicle vehicle = restClient.get()
                    .uri(props.apiUrl() + "{reg}", reg)
                    .header("Authorization", "Bearer " + token.accessToken())
                    .header("X-API-Key", props.apiKey())
                    .retrieve()
                    .body(DvsaVehicle.class);
            return Optional.ofNullable(vehicle);
        } catch (HttpClientErrorException.NotFound e) {
            return Optional.empty();                       // DVSA has no record of reg = not found
        }
    }
}
