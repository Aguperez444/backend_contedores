package com.tp.contenedores.infrastructure.adapters;

import com.tp.contenedores.application.ports.IOSRMAdapter;
import com.tp.contenedores.infrastructure.web.DTO.response.OSRM.OSRMRouteResponse;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OSRMHttpAdapter implements IOSRMAdapter {

    private final RestTemplate restTemplate;

    public OSRMHttpAdapter(RestTemplateBuilder builder) {
        this.restTemplate = builder.build();
    }

    @Override
    public OSRMRouteResponse consultarRuta(String coordenadas) {

        String url = String.format(
                "https://router.project-osrm.org/route/v1/driving/%s?overview=false&alternatives=2&steps=false&geometries=geojson",
                coordenadas
        );
        return restTemplate.getForObject(url, OSRMRouteResponse.class);
    }
}

