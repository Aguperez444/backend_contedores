package com.tp.contenedores.apigateway.infrastructure.security;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import java.util.*;
import java.util.stream.Collectors;

public class KeycloakRoleConverter implements Converter<Jwt, Collection<GrantedAuthority>> {

    @Override
    public Collection<GrantedAuthority> convert(Jwt jwt) {
        // Manejo seguro de estructura realm_access
        Map<String, Object> realmAccessMap = jwt.getClaim("realm_access");
        if (realmAccessMap == null) {
            return Collections.emptyList();
        }
        Object rolesObj = realmAccessMap.get("roles");
        if (!(rolesObj instanceof Collection<?> rolesCollection)) {
            return Collections.emptyList();
        }

        return rolesCollection.stream()
                .filter(Objects::nonNull)
                .map(Object::toString)
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(role -> "ROLE_" + role.toUpperCase()) // prefijo + mayúsculas por convención
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());
    }
}