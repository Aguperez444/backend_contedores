package com.tp.contenedores.infrastructure.web.controllers;

import com.tp.contenedores.infrastructure.security.KeycloakService;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final KeycloakService keycloakService;
    private final RestTemplate restTemplate;

    public AuthController(KeycloakService keycloakService) {
        this.keycloakService = keycloakService;
        this.restTemplate = new RestTemplate();
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestParam String username,
                                     @RequestParam String password) {

        String url = "http://localhost:8080/realms/TPBackend/protocol/openid-connect/token";

        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add("grant_type", "password");
        body.add("client_id", "backend-spring");
        body.add("client_secret", "X9Vhffu47idMZaJSBAQ2rNFT5iicF3oh");
        body.add("username", username);
        body.add("password", password);

        return restTemplate.postForObject(url, body, Map.class);
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestParam String username, @RequestParam String password){

        String token = keycloakService.getAdminToken();

        String url = "http://localhost:8080/admin/realms/TPBackend/users";

        Map<String, Object> user = new HashMap<>();
        user.put("username", username);
        user.put("enabled", true);

        Map<String, Object> cred = new HashMap<>();
        cred.put("type", "password");
        cred.put("value", password);
        cred.put("temporary", false);
        List<Map<String, Object>> credentials = new ArrayList<>();
        credentials.add(cred);
        user.put("credentials", credentials);

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);
        headers.set("Content-Type", "application/json");

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(user, headers);

        ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);

        return ResponseEntity.status(response.getStatusCode()).body("Usuario creado");
    }

}