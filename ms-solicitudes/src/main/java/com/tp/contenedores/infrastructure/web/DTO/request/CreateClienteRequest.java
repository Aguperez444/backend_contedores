package com.tp.contenedores.infrastructure.web.DTO.request;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateClienteRequest {
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;
    private Integer ciudadId;
    private String calle;
    private String altura;
    private String userId;
}
