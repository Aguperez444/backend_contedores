package com.tp.contenedores.infrastructure.web.DTO.request;

import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class GetRutasTentativasRequest {
    private Double origenLat;
    private Double origenLng;
    private Double destinoLat;
    private Double destinoLng;
    private String calleOrigen;
    private String calleDestino;
    private String alturaOrigen;
    private String alturaDestino;
    private Integer ciudadOrigenId;
    private Integer ciudadDestinoId;
    private Integer contenedorId;
}
