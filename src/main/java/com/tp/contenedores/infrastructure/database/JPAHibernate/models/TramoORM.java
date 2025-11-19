package com.tp.contenedores.infrastructure.database.JPAHibernate.models;


import com.tp.contenedores.domain.models.EstadoTramo;
import com.tp.contenedores.domain.models.TipoTramo;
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
@Inheritance(strategy = InheritanceType.JOINED)
public class TramoORM {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tramo_id")
    private Integer tramoId;


    @Column(name = "orden")
    private Integer orden;

    @Column(name = "tipo_tramo_id")
    private TipoTramo tipoTramo;

    @Column(name = "estado_tramo_id")
    private EstadoTramo estadoTramo;

    @OneToOne
    @JoinColumn(name = "geo_localizacion_origen_id")
    private GeoLocalizacionORM localizacionOrigen;

    @OneToOne
    @JoinColumn(name = "geo_localizacion_destino_id")
    private GeoLocalizacionORM localizacionDestino;

    @Column(name = "costo_estimado")
    private Double costoEstimado;

    @Column(name = "costo_real")
    private Double costoReal;

    @ManyToOne
    @JoinColumn(name = "tarifa_id")
    private TarifaBaseORM tarifa;

    @Column(name = "fecha_hora_inicio_estimada")
    private Date fechaHoraInicioEstimada;

    @Column(name = "fecha_hora_fin_estimada")
    private Date fechaHoraFinEstimada;

    @Column(name = "fecha_hora_inicio_real")
    private Date fechaHoraInicioReal;

    @Column(name = "fecha_hora_fin_real")
    private Date fechaHoraFinReal;

    @ManyToOne
    @JoinColumn(name = "camion_id")
    private CamionORM camion;
}

