package com.tp.contenedores.infrastructure.web.DTO.response.MSCamiones;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TransportistaResponse {
    private Integer transportistaId;
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;
}