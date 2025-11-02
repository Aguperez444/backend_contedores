package com.tp.contenedores.infrastructure.database.JPAHibernate.models;

import com.tp.contenedores.domain.models.Rol;
import com.tp.contenedores.infrastructure.database.JPAHibernate.mappers.RolMapper;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "usuario")
@Inheritance(strategy = InheritanceType.JOINED)
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "usuario_id")
    private Integer usuarioId;

    @Column(unique = true, name = "nombre_usuario")
    private String nombreUsuario;

    @Column(unique = true, name = "email")
    private String email;

    @Column(name = "rol_id", nullable = false)
    @Convert(converter = RolMapper.class)
    private Rol rol;

    @Column(name = "contra_hash")
    private String password;

}
