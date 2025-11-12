package com.tp.contenedores.infrastructure.database.JPAHibernate.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "cliente")
@Inheritance(strategy = InheritanceType.JOINED)
public class ClienteORM {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cliente_id")
    private Integer clienteId;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "apellido")
    private String apellido;

    @Column(name = "email")
    private String email;

    @Column(name = "telefono")
    private String telefono;

    @ManyToOne
    @JoinColumn(name = "ciudad_id", nullable = false)
    private CiudadORM ciudad;

    @Column(name = "calle")
    private String calle;

    @Column(name = "altura")
    private String Altura;

    @Column(name = "user_id")
    private String userId;
}
