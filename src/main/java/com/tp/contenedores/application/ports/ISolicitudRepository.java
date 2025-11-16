package com.tp.contenedores.application.ports;

import com.tp.contenedores.domain.models.Solicitud;

import java.util.List;
import java.util.Optional;

public interface ISolicitudRepository {
    Optional<Solicitud> findById(Integer id);
    Solicitud createNew(Solicitud solicitud);
    Solicitud update(Solicitud solicitud);
    void deleteById(Integer id);
    List<Solicitud> findAll();
}
