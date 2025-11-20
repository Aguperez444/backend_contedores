package com.tp.contenedores.infrastructure.web.DTO.request;

import lombok.Data;

@Data
public class CreateSolicitudRequest {
    //Datos del cliente
    private Integer clienteId;
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;
    private Integer ciudadId;
    private String calle;
    private String altura;
    private String userId;

    //Datos del contenedor
    private Double pesoToneladas;
    private Double volumenLts;

    //Datos del Origen
    private Double longitudOrigen;
    private Double latitudOrigen;

    //Datos del Destino
    private Double longitudDestino;
    private Double latitudDestino;
}
