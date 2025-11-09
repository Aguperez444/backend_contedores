package com.tp.contenedores.infrastructure.security;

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
        String url = "http://localhost:8080/realms/TPBackend/protocol/openid-connect/token";

        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add("grant_type", "password");
        body.add("client_id", "admin-cli");
        body.add("username", "vox"); // usuario admin de Keycloak
        body.add("password", "1234"); // clave de admin

        Map<String, Object> response = restTemplate.postForObject(url, body, Map.class);

        return (String) response.get("access_token");
    }

}
