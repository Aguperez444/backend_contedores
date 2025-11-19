package com.tp.contenedores.infrastructure.web.DTO.request;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UpdateTarifaBaseRequest {
    private Integer tarifaBaseId;
    private Double costoKm;
    private Double costoLitros;
    private Double costoGestionTramo;
}
