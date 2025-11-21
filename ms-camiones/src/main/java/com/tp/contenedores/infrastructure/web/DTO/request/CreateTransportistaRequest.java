package com.tp.contenedores.infrastructure.web.DTO.request;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateTransportistaRequest {
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;
    private String userId;
}
