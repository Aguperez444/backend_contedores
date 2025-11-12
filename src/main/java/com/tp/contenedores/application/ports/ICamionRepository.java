package com.tp.contenedores.application.ports;
import com.tp.contenedores.domain.models.Camion;


import java.util.List;
import java.util.Optional;

public interface ICamionRepository {
    Optional<Camion> findById(Integer id);
    Camion createNew(Camion cambioEstadoContenedor);
    Camion update(Camion cambioEstadoContenedor);
    void delete(Camion cambioEstadoContenedor);
    List<Camion> findAll();

}
