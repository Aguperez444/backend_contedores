package com.tp.contenedores.camiones.domain.models;
import lombok.Data;

@Data
public class Transportista {
    private Integer transportista_id;
    private String nombre;
    private String apellido;
    private String dni;
    private String email;
    private String telefono;
}



