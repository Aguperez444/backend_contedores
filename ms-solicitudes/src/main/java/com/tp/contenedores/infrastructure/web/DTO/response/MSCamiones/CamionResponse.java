package com.tp.contenedores.infrastructure.web.DTO.response.MSCamiones;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CamionResponse {
    private Integer camionId;
    private TipoCamionResponse tipoCamion;
    private String patente;
    private Double capacidadMaxPesoToneladas;
    private Double capacidadMaxVolumenLts;
    private Double consumoCombustiblePorKmLts;
    private Double costoBasePorKm;
    private Boolean disponible;
    private TransportistaResponse transportista;
}
