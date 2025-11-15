package com.tp.contenedores.infrastructure.web.DTO.request;

import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class GetRutasTentativasRequest {
    private double origenLat;
    private double origenLng;
    private double destinoLat;
    private double destinoLng;
}
