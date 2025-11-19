package com.tp.contenedores.domain.models;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Usuario {
    private Integer usuarioId;
    private String nombreDeUsuario;
    private String email;
    private Rol rol;
    private String password;
}
