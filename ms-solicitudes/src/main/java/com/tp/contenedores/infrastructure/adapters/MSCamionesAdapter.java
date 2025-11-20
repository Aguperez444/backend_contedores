package com.tp.contenedores.infrastructure.adapters;

import com.tp.contenedores.application.ports.IMSCamionesAdapter;
import com.tp.contenedores.infrastructure.web.DTO.response.MSCamiones.TarifaBaseResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Service
public class MSCamionesAdapter implements IMSCamionesAdapter {

    @Value("${ms.camiones.url}")
    private String msCamionesUrl;


    private final RestTemplate restTemplate;

    public MSCamionesAdapter(RestTemplateBuilder builder) {
        this.restTemplate = builder.build();
    }

    public TarifaBaseResponse findTarifaBaseByParameters(Double pesoToneladas, Double volumenLts){
        try{
            String url = String.format(
                    "%s/tarifa_base/find/%s/%s",
                    msCamionesUrl, pesoToneladas, volumenLts
            );
            return restTemplate.getForObject(url, TarifaBaseResponse.class);
        } catch (RestClientException e) {
            throw new RuntimeException("Error al consultar tarifa base en MS-Camiones", e);
    }
    }

}
