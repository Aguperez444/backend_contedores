package com.tp.contenedores.infrastructure.web.DTO.request;

import com.tp.contenedores.domain.models.Ciudad;
import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class GetRutasTentativasRequest {
    private double origenLat;
    private double origenLng;
    private double destinoLat;
    private double destinoLng;
    private String calleOrigen;
    private String calleDestino;
    private Integer alturaOrigen;
    private Integer alturaDestino;
    private Ciudad ciudadOrigen;
    private Ciudad ciudadDestino;
}
