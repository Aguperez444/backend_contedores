package com.tp.contenedores.application.ports;

import com.tp.contenedores.domain.models.Solicitud;

import java.util.List;
import java.util.Optional;

public interface ISolicitudRepository {
    Optional<Solicitud> findById(Integer id);
    Solicitud createNew(Solicitud solicitud);
    Solicitud update(Solicitud solicitud);
    List<Solicitud> findAll();
    Solicitud findByContenedor(Integer idContenedor);
}
