package com.tp.contenedores.infrastructure.database.JPAHibernate.models;

import com.tp.contenedores.domain.models.*;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "tramo")
public class TramoORM {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tramo_id")
    private Integer tramoId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ruta_id", nullable = false)
    private Ruta ruta;

    //todo chequear que carajo es orden en la tabla (creo que es si fue el 1er, 2do o 3r tramo de la ruta, pero ni idea)
    @Column(name = "orden")
    private Integer orden;

    @JoinColumn(name = "tipo_tramo_id", nullable = false)
    private TipoTramoORM tipoTramo;

    @JoinColumn(name = "estado_tramo_id", nullable = false)
    private EstadoTramoORM estadoTramo;

    @JoinColumn(name = "deposito_id", nullable = false)
    private DepositoORM depositoOrigen;

    @JoinColumn(name = "deposito_id", nullable = false)
    private DepositoORM depositoDestino;

    @Column(name = "costo_estimado")
    private Double costoEstimado;

    @Column(name = "costo_real")
    private Double costoReal;

    @JoinColumn(name = "tarifa_id", nullable = false)
    private TarifaBaseORM tarifa;

    @Column(name = "fecha_hora_inicio_estimada")
    private Date fechaHoraInicioEstimada;

    @Column(name = "fecha_hora_fin_estimada")
    private Date fechaHoraFinEstimada;

    @Column(name = "fecha_hora_inicio_real")
    private Date fechaHoraInicioReal;

    @Column(name = "fecha_hora_fin_real")
    private Date fechaHoraFinReal;

    @JoinColumn(name = "camion_id", nullable = false)
    private CamionORM camion;

}
