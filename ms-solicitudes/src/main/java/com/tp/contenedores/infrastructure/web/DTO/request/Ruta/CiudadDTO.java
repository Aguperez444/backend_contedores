package com.tp.contenedores.infrastructure.web.DTO.request.Ruta;

import lombok.Data;

@Data
public class CiudadDTO {
    private Integer ciudadId;
    private String nombre;
    private String codigoPostal;
    private Integer provinciaId;
}

