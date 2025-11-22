package com.tp.contenedores.infrastructure.adapters;

import com.tp.contenedores.application.ports.IMSCamionesAdapter;
import com.tp.contenedores.infrastructure.web.DTO.response.MSCamiones.CamionResponse;
import com.tp.contenedores.infrastructure.web.DTO.response.MSCamiones.TarifaBaseResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpMethod;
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

    @Override
    public TarifaBaseResponse findTarifaBaseById(Integer id) {
        try {
            String url = String.format("%s/tarifa_base/%s", msCamionesUrl, id);
            return restTemplate.getForObject(url, TarifaBaseResponse.class);
        } catch (RestClientException e) {
            throw new RuntimeException("Error al consultar tarifa base en MS-Camiones", e);
        }
    }

    @Override
    public CamionResponse findCamionById(Integer id) {
        try {
            String url = String.format("%s/camion/%s", msCamionesUrl, id);
            return restTemplate.getForObject(url, CamionResponse.class);
        } catch (RestClientException e) {
            throw new RuntimeException("Error al buscar camion por ID en MS-Camiones", e);
        }
    }

    @Override
    public Boolean pasarCamionAOcupado(Integer camionId) {

        try {
            String url = String.format("%s/camion/ocupar/%s", msCamionesUrl, camionId);
            return restTemplate.exchange(url, HttpMethod.PATCH, null, Boolean.class).getBody();
        }catch (RestClientException e) {
            throw new RuntimeException("Error al ocupar camion en MS-Camiones", e);
        }

    }

    @Override
    public Boolean pasarCamionADisponible(Integer camionId) {
        try {
            String url = String.format("%s/camion/liberar/%s", msCamionesUrl, camionId);
            return restTemplate.exchange(url, HttpMethod.PATCH, null, Boolean.class).getBody();
        }catch (RestClientException e) {
            throw new RuntimeException("Error al ocupar camion en MS-Camiones", e);
        }
    }

}
