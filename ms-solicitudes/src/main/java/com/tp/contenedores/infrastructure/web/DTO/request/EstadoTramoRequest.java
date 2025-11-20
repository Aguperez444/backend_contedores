package com.tp.contenedores.infrastructure.web.DTO.request;

import lombok.Data;

@Data
public class EstadoTramoRequest {
    private Integer solicitudId;
    private Integer tramoId;
    private Double ltsCombustibleConsumido;
    private Double distanciaRecorridaKm;
}
