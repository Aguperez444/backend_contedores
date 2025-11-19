package com.tp.contenedores.domain.models;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Cliente {
    private Integer clienteId;
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;
    private Ciudad ciudad;
    private String calle;
    private String Altura;
    private String userId;
}
