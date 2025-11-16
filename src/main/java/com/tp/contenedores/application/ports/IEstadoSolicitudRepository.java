package com.tp.contenedores.application.ports;

import com.tp.contenedores.domain.models.EstadoSolicitud;

import java.util.List;
import java.util.Optional;

public interface IEstadoSolicitudRepository {
    Optional<EstadoSolicitud> findById(Integer id);
    Optional<EstadoSolicitud> findByNombre(String nombre);
    EstadoSolicitud createNew(EstadoSolicitud estadoSolicitud);
    List<EstadoSolicitud> findAll();
}
