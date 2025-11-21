package com.tp.contenedores.infrastructure.web.DTO.request;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UpdateCamionRequest {
    private Integer camionId;
    private Integer tipoCamionId;
    private Double capacidad_max_peso_ton;
    private Double capacidad_max_vol_lts;
    private Double consumo_combustible_por_km_lts;
    private Double costo_base_km;
    private Boolean disponible;
    private Integer transportistaId;
}
