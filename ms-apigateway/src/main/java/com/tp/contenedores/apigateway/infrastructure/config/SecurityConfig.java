package com.tp.contenedores.apigateway.infrastructure.config;


import com.tp.contenedores.apigateway.infrastructure.security.KeycloakRoleConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    // esta clase permite deshabilitar la seguridad de springboot para los endpoints de este proyecto
    // esto, CLARAMENTE, es para usar durante el desarrollo, hay que desactivar esto cuando enviemos
    // el tp para corrección, o apenas empecemos a usar los JWT

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        JwtAuthenticationConverter jwtAuthConverter = new JwtAuthenticationConverter();
        jwtAuthConverter.setJwtGrantedAuthoritiesConverter(new KeycloakRoleConverter());

        http
                .csrf(AbstractHttpConfigurer::disable) // Borrar luego de desarrollar
                .httpBasic(AbstractHttpConfigurer::disable) // Desactiva HTTP Basic
                .formLogin(AbstractHttpConfigurer::disable) // Desactiva form login
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/auth/**").permitAll() // login/register públicos
                        .anyRequest().authenticated()
                )
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(jwt -> jwt.jwtAuthenticationConverter(jwtAuthConverter))
                );
        return http.build();
    }
}