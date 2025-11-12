package com.tp.contenedores.application.ports;
import com.tp.contenedores.domain.models.Camion;


import java.util.List;
import java.util.Optional;

public interface ICamionRepository {
    Optional<Camion> findById(Integer id);
    Camion createNew(Camion camion);
    Camion update(Camion camion);
    void delete(Camion camion);
    List<Camion> findAll();

}
