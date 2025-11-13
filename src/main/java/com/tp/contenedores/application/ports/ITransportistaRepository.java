package com.tp.contenedores.application.ports;


import com.tp.contenedores.domain.models.Transportista;

import java.util.List;
import java.util.Optional;

public interface ITransportistaRepository {
    Optional<Transportista> findById(Integer id);
    Transportista createNew(Transportista transportista);
    List<Transportista> findAll();
}
