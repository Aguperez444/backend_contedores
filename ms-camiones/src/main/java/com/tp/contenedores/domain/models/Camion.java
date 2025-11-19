package com.tp.contenedores.domain.models;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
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
