package com.tp.contenedores.apigateway.infrastructure.security;

import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class KeycloakService {

    private final RestTemplate restTemplate;

    public KeycloakService() {
        this.restTemplate = new RestTemplate();
    }

    public String getAdminToken() {
        String url = "http://localhost:8081/realms/TPBackend/protocol/openid-connect/token";

        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add("grant_type", "client_credentials");
        body.add("client_id", "backend-spring");
        body.add("client_secret", "ZNZzkNfP8Ewwpt1lLJVQvx72NUwXmL02");

        Map<String, Object> response = restTemplate.postForObject(url, body, Map.class);

        return (String) response.get("access_token");
    }

}
