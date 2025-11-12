package com.tp.contenedores.infrastructure.database.JPAHibernate.models;

import com.tp.contenedores.domain.models.CambioEstadoContenedor;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "contenedor")
@Inheritance(strategy = InheritanceType.JOINED)
public class ContenedorORM {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "contenedor_id")
    private Integer contenedorId;

    @Column(name = "peso_toneladas")
    private double pesoToneladas;

    @Column(name = "volumen_lts")
    private double volumenLts;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "contenedor_id", nullable = false)
    private List<CambioEstadoContenedorORM> cambioEstadoContenedor;
}
