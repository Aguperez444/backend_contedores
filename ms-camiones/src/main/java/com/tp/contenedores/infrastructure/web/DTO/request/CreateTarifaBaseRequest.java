package com.tp.contenedores.infrastructure.web.DTO.request;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateTarifaBaseRequest {
    private Double costoKm;
    private Double costoLitros;
    private Integer tipoCamionId;
    private Double costoGestionTramo;
}
