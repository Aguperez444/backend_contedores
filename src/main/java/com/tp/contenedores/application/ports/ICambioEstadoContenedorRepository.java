package com.tp.contenedores.application.ports;

import com.tp.contenedores.domain.models.CambioEstadoContenedor;
import com.tp.contenedores.domain.models.EstadoContenedor;

import java.util.List;
import java.util.Optional;

public interface ICambioEstadoContenedorRepository {

    Optional<CambioEstadoContenedor> findById(Integer id);
    List<CambioEstadoContenedor> findByEstadoContenedor(EstadoContenedor estadoContenedor);
    CambioEstadoContenedor createNew(CambioEstadoContenedor cambioEstadoContenedor);
    CambioEstadoContenedor update(CambioEstadoContenedor cambioEstadoContenedor);
    void delete(CambioEstadoContenedor cambioEstadoContenedor);
    List<CambioEstadoContenedor> findAll();
}
