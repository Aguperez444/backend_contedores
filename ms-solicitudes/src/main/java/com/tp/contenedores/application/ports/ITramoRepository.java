package com.tp.contenedores.application.ports;


import com.tp.contenedores.domain.models.Tramo;

import java.util.List;
import java.util.Optional;

public interface ITramoRepository {

    Optional<Tramo> findById(Integer id);
    Tramo createNew(Tramo tramo);
    Tramo update(Tramo tramo);
    void delete(Tramo tramo);
    List<Tramo> findAll();

}