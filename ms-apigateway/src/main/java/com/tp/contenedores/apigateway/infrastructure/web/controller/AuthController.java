package com.tp.contenedores.apigateway.infrastructure.web.controller;

import com.tp.contenedores.apigateway.infrastructure.security.KeycloakService;
import com.tp.contenedores.apigateway.infrastructure.security.RegisterDTO;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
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

        String url = "http://localhost:8081/realms/TPBackend/protocol/openid-connect/token";

        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add("grant_type", "password");
        body.add("client_id", "backend-spring");
        body.add("client_secret", "ZNZzkNfP8Ewwpt1lLJVQvx72NUwXmL02");
        body.add("username", username);
        body.add("password", password);

        return restTemplate.postForObject(url, body, Map.class);
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@RequestBody RegisterDTO registerDTO) {

        try {
            String username = registerDTO.getUsername();
            String password = registerDTO.getPassword();
            String token = keycloakService.getAdminToken();

            if (token == null || token.isEmpty()) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body(Map.of("error", "No se pudo obtener el token de administrador"));
            }

            String url = "http://localhost:8081/admin/realms/TPBackend/users";

            Map<String, Object> user = new HashMap<>();
            user.put("username", username);
            user.put("enabled", true);
            user.put("emailVerified", true);

            Map<String, Object> cred = new HashMap<>();
            cred.put("type", "password");
            cred.put("value", password);
            cred.put("temporary", false);
            List<Map<String, Object>> credentials = new ArrayList<>();
            credentials.add(cred);
            user.put("credentials", credentials);

            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", "Bearer " + token);
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<Map<String, Object>> request = new HttpEntity<>(user, headers);

            ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);

            if (response.getStatusCode().is2xxSuccessful()) {
                return ResponseEntity.status(HttpStatus.CREATED)
                        .body(Map.of("message", "Usuario creado exitosamente", "username", username));
            } else {
                return ResponseEntity.status(response.getStatusCode())
                        .body(Map.of("error", "Error al crear usuario"));
            }

        } catch (HttpClientErrorException.Forbidden e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of(
                            "error", "Permisos insuficientes para crear usuarios",
                            "details", "El token de administrador no tiene los permisos necesarios. " +
                                    "Verifica que el cliente tenga el rol 'manage-users' en el realm TPBackend"
                    ));
        } catch (HttpClientErrorException e) {
            return ResponseEntity.status(e.getStatusCode())
                    .body(Map.of(
                            "error", "Error de Keycloak",
                            "details", e.getResponseBodyAsString()
                    ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                            "error", "Error interno al crear usuario",
                            "details", e.getMessage()
                    ));
        }

    }
}