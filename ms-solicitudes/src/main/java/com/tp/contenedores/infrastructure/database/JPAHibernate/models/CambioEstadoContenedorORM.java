package com.tp.contenedores.infrastructure.database.JPAHibernate.models;

import com.tp.contenedores.domain.models.EstadoContenedor;
import com.tp.contenedores.infrastructure.database.JPAHibernate.mappers.EstadoContenedorMapper;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "cambio_estado_contenedor")
public class CambioEstadoContenedorORM {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cambio_estado_contenedor_id")
    private Integer cambioEstadoContenedorId;

    @Column(name = "fecha_inicio")
    private Date fechaInicio;

    @Column(name = "fecha_fin")
    private Date fechaFin;

    @Column(name = "estado_contenedor_id", nullable = false)
    @Convert(converter = EstadoContenedorMapper.class)
    private EstadoContenedor estadoContenedor;


}
