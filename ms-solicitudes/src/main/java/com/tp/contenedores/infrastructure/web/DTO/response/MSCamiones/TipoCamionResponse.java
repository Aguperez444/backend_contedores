package com.tp.contenedores.infrastructure.web.DTO.response.MSCamiones;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TipoCamionResponse {
    private Integer tipoCamionId;
    private String descripcion;
    private Double capacidadMaxPesoToneladas;
    private Double capacidadMaxVolumenLts;
    private Double consumoCombustiblePromedioLts;
}