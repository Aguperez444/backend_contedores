package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ITramoRepository;
import com.tp.contenedores.domain.exceptions.TramoNotFoundException;
import com.tp.contenedores.domain.models.Tramo;
import jakarta.transaction.Transactional;

import java.util.Optional;

public class AsignarCamionATramo {


    private final ITramoRepository tramoRepository;

    public AsignarCamionATramo(ITramoRepository tramoRepository) {
        this.tramoRepository = tramoRepository;
    }

    @Transactional
    public Tramo execute (Integer tramoId, Integer camionId) {

        //TODO adaptar la conversion a MS camiones
        //cargar camion de MS camiones


        //cargar tramo de DB
        Optional<Tramo> tramoOpt = this.tramoRepository.findById(tramoId);
        Tramo tramo = tramoOpt.orElseThrow(() -> new TramoNotFoundException(tramoId));

        //setear camion en tramo

        return this.tramoRepository.update(tramo);
    }
}
