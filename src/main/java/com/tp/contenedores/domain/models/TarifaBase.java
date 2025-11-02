package com.tp.contenedores.domain.models;

import lombok.Data;

@Data
public class TarifaBase {
    private Integer tarifaBaseId;
    private Double costoKm;
    private Double costoLitros;
    private TipoCamion tipoCamion;
}
