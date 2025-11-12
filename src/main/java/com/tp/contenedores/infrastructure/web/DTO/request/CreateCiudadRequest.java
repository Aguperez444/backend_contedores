package com.tp.contenedores.infrastructure.web.DTO.request;

import com.tp.contenedores.domain.models.Provincia;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateCiudadRequest {
    private String nombre;
    private String codigoPostal;
    private Integer provinciaId;
}
