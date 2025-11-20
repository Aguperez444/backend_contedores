package com.tp.contenedores.domain.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;

@Data
@AllArgsConstructor
public class Contenedor {
    private Integer contenedorId;
    private Double pesoToneladas;
    private Double volumenLts;
    private List<CambioEstadoContenedor> cambioEstadoContenedor;
}
