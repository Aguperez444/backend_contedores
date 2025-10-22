package com.tp.contenedores.camiones.domain.models;

import lombok.Data;

@Data
public class TipoCamion {
    private Integer tipoCamionId;
    private String descripcion;
    private Double capacidadMaxPesoToneladas;
    private Double capacidadMaxVolumenLts;
    private Double consumoCombustiblePromedioLts;

}

