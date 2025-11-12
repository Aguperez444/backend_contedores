package com.tp.contenedores.infrastructure.database.JPAHibernate.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "estado_contenedor")
@Inheritance(strategy = InheritanceType.JOINED)
public class EstadoContenedorORM {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "estado_contenedor_id")
    private Integer estadoContenedorId;

    @Column(name = "nombre")
    private String nombre;
}
