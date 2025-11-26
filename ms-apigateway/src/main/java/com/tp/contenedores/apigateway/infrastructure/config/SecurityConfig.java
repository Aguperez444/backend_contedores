package com.tp.contenedores.apigateway.infrastructure.config;

import com.tp.contenedores.apigateway.infrastructure.security.KeycloakRoleConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod; // agregado para usar métodos HTTP en pathMatchers
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.ReactiveJwtAuthenticationConverterAdapter;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityWebFilterChain springSecurityFilterChain(ServerHttpSecurity http) {

        // Converter SERVLET → adaptado a REACTIVO
        JwtAuthenticationConverter delegate = new JwtAuthenticationConverter();
        delegate.setJwtGrantedAuthoritiesConverter(new KeycloakRoleConverter());

        // Adaptamos el converter a WebFlux
        var reactiveJwtConverter = new ReactiveJwtAuthenticationConverterAdapter(delegate);

        return http
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                .httpBasic(ServerHttpSecurity.HttpBasicSpec::disable)
                .formLogin(ServerHttpSecurity.FormLoginSpec::disable)
                .authorizeExchange(exchange -> exchange
                        // Endpoints de autenticación (si existen) públicos
                        .pathMatchers("/auth/**").permitAll()

                        // === MS SOLICITUDES ===
                        // Registrar nueva solicitud de transporte (CLIENTE)
                        .pathMatchers(HttpMethod.POST, "/api/solicitudes/solicitud").hasRole("CLIENTE")
                        // Asignar ruta a solicitud (OPERADOR o ADMINISTRADOR)
                        .pathMatchers(HttpMethod.POST, "/api/solicitudes/solicitud/asignar").hasAnyRole("OPERADOR")
                        // Consultar estado transporte de un contenedor (CLIENTE u OPERADOR/ADMINISTRADOR)
                        .pathMatchers(HttpMethod.GET, "/api/solicitudes/container/state/**").hasAnyRole("CLIENTE", "OPERADOR")
                        // Consultar rutas tentativas (OPERADOR / ADMINISTRADOR)
                        .pathMatchers(HttpMethod.POST, "/api/solicitudes/route/tentativas").hasAnyRole("OPERADOR")
                        // Asignar camión a tramo (OPERADOR / ADMINISTRADOR)
                        .pathMatchers(HttpMethod.PUT, "/api/solicitudes/tramos/asignar-camion").hasAnyRole("OPERADOR")
                        // Inicio / fin de tramo (TRANSPORTISTA)
                        .pathMatchers(HttpMethod.PUT, "/api/solicitudes/tramos/inicio/**").hasRole("TRANSPORTISTA")
                        .pathMatchers(HttpMethod.PUT, "/api/solicitudes/tramos/fin").hasRole("TRANSPORTISTA")
                        // Contenedores pendientes de entrega (OPERADOR / ADMINISTRADOR)
                        .pathMatchers(HttpMethod.GET, "/api/solicitudes/container/pendientes").hasAnyRole("OPERADOR")

                        // === MS CAMIONES ===
                        // Ocupar / liberar camión (TRANSPORTISTA u OPERADOR / ADMINISTRADOR)
                        .pathMatchers(HttpMethod.PATCH, "/api/camiones/camion/ocupar/**").hasAnyRole("TRANSPORTISTA", "OPERADOR")
                        .pathMatchers(HttpMethod.PATCH, "/api/camiones/camion/liberar/**").hasAnyRole("TRANSPORTISTA", "OPERADOR")

                        // Cualquier otro endpoint requiere autenticación (sin restricción de rol específica)
                        .anyExchange().authenticated()
                )
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(jwt -> jwt.jwtAuthenticationConverter(reactiveJwtConverter))
                )
                .build();
    }
}
