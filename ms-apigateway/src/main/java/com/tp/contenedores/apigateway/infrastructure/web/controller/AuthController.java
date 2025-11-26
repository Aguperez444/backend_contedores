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
import java.net.URI; // import para leer Location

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

        String url = "http://keycloak:8080/realms/TPBackend/protocol/openid-connect/token";

        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add("grant_type", "password");
        body.add("client_id", "api-gateway");
        body.add("client_secret", "api-gateway-secret");
        body.add("username", username);
        body.add("password", password);

        return restTemplate.postForObject(url, body, Map.class);
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@RequestBody RegisterDTO registerDTO) {

        try {
            String username = registerDTO.getUsername();
            String password = registerDTO.getPassword();
            String role = registerDTO.getRole();
            String token = keycloakService.getAdminToken();

            if (token == null || token.isEmpty()) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body(Map.of("error", "No se pudo obtener el token de administrador"));
            }

            String url = "http://keycloak:8080/admin/realms/TPBackend/users";

            Map<String, Object> user = new HashMap<>();
            user.put("username", username);
            user.put("enabled", true);
            user.put("emailVerified", false);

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
                // Extraer userId desde el header Location
                String userId = null;
                URI location = response.getHeaders().getLocation();
                if (location != null) {
                    String path = location.getPath();
                    int idx = path.lastIndexOf('/');
                    if (idx != -1 && idx + 1 < path.length()) {
                        userId = path.substring(idx + 1);
                    }
                } else {
                    List<String> locs = response.getHeaders().get("Location");
                    if (locs != null && !locs.isEmpty()) {
                        String path = locs.get(0);
                        int idx = path.lastIndexOf('/');
                        if (idx != -1 && idx + 1 < path.length()) {
                            userId = path.substring(idx + 1);
                        }
                    }
                }

                // Si hay rol solicitado, asignarlo
                if (userId != null && role != null && !role.isBlank()) {
                    try {
                        // Buscar representación del rol
                        String roleUrl = "http://keycloak:8080/admin/realms/TPBackend/roles/" + role;
                        HttpEntity<Void> roleReq = new HttpEntity<>(headers);
                        ResponseEntity<Map> roleResp = restTemplate.exchange(roleUrl, HttpMethod.GET, roleReq, Map.class);
                        Map roleRep = roleResp.getBody();
                        if (roleRep == null || roleRep.get("id") == null || roleRep.get("name") == null) {
                            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                                    .body(Map.of("error", "Rol inválido", "details", "No se pudo obtener la representación del rol: " + role));
                        }
                        // Asignar rol al usuario (realm level)
                        String mappingUrl = "http://keycloak:8080/admin/realms/TPBackend/users/" + userId + "/role-mappings/realm";
                        List<Map<String, Object>> roles = new ArrayList<>();
                        Map<String, Object> roleBody = new HashMap<>();
                        roleBody.put("id", roleRep.get("id"));
                        roleBody.put("name", roleRep.get("name"));
                        roles.add(roleBody);

                        HttpEntity<List<Map<String, Object>>> mapReq = new HttpEntity<>(roles, headers);
                        restTemplate.postForEntity(mappingUrl, mapReq, Void.class);

                        return ResponseEntity.status(HttpStatus.CREATED)
                                .body(Map.of("message", "Usuario creado y rol asignado", "username", username, "role", role));
                    } catch (HttpClientErrorException.NotFound nf) {
                        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                                .body(Map.of("error", "Rol no encontrado", "role", role));
                    }
                }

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