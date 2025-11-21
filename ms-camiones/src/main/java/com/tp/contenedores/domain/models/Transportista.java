package com.tp.contenedores.domain.models;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Transportista {
    private Integer transportista_id;
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;
    private String userId;
}



