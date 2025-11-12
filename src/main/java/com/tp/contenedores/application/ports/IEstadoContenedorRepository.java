package com.tp.contenedores.application.ports;

import com.tp.contenedores.domain.models.EstadoContenedor;

import java.util.List;
import java.util.Optional;

public interface IEstadoContenedorRepository {

    Optional<EstadoContenedor> findById(Integer id);
    List<EstadoContenedor> findByNombre(String nombre);
    EstadoContenedor createNew(EstadoContenedor estadoContenedor);
    EstadoContenedor update(EstadoContenedor estadoContenedor);
    void delete(EstadoContenedor estadoContenedor);
    List<EstadoContenedor> findAll();

}
