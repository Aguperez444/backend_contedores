package com.tp.contenedores.camiones.domain.models;

import lombok.Data;

@Data
public class Camion {
    private Integer camionId;
    private TipoCamion tipoCamion;
    private String patente;
    private Double capacidadMaxPesoToneladas;
    private Double capacidadMaxVolumenLts;
    private Double consumoCombustiblePorKmLts;
    private Double costoBasePorKm;
    private Boolean disponible;
    private Transportista transportista;
}
