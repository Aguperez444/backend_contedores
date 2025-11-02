package com.tp.contenedores.domain.models;

import java.util.List;

public class Contenedor {
    private Integer contenedorId;
    private double pesoToneladas;
    private double volumenLts;
    private List<CambioEstadoContenedor> cambioEstadoContenedor;
}
