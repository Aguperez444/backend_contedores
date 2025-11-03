package com.tp.contenedores.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    // esta clase permite deshabilitar la seguridad de springboot para los endpoints de este proyecto
    // esto, CLARAMENTE, es para usar durante el desarrollo, hay que desactivar esto cuando enviemos
    // el tp para corrección, o apenas empecemos a usar los JWT

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable) // desactiva CSRF (no recomendado en producción)
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll() // permite todo sin login
                )
                .formLogin(AbstractHttpConfigurer::disable) // desactiva el form de login
                .httpBasic(AbstractHttpConfigurer::disable); // desactiva autenticación básica
        return http.build();
    }
}