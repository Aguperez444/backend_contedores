package com.tp.contenedores.infrastructure.web.controllers;


import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final RestTemplate restTemplate = new RestTemplate();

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
}