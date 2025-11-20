package com.tp.contenedores.infrastructure.web.DTO.response.MSCamiones;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TarifaBaseResponse {
    private Integer tarifaBaseId;
    private Double costoKm;
    private Double costoLitros;
    private TipoCamionResponse tipoCamion;
    private Double costoGestionTramo;
}

