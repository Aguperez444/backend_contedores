package com.tp.contenedores.application.ports;

import com.tp.contenedores.domain.models.Ciudad;

import java.util.List;
import java.util.Optional;

public interface ICiudadRepository {
    Optional<Ciudad> findById(Integer id);
    Ciudad createNew(Ciudad ciudad);
    List<Ciudad> findAll();
}
