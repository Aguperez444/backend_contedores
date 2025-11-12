package com.tp.contenedores.application.ports;

import com.tp.contenedores.domain.models.Contenedor;

import java.util.List;
import java.util.Optional;

public interface IContenedorRepository {

    Optional<Contenedor> findById(Integer id);
    Contenedor createNew(Contenedor contenedor);
    Contenedor update(Contenedor contenedor);
    void delete(Contenedor contenedor);
    List<Contenedor> findAll();

}
