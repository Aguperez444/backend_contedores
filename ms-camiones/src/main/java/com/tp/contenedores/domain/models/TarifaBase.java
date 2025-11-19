package com.tp.contenedores.domain.models;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TarifaBase {
    private Integer tarifaBaseId;
    private Double costoKm;
    private Double costoLitros;
    private TipoCamion tipoCamion;
    private Double costoGestionTramo;
}
