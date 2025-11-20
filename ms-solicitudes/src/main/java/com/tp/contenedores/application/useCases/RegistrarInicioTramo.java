package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ITramoRepository;
import com.tp.contenedores.domain.exceptions.NullIdException;
import com.tp.contenedores.domain.exceptions.TramoNotFoundException;
import com.tp.contenedores.domain.models.EstadoTramo;
import com.tp.contenedores.domain.models.Tramo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.Optional;

@Service
@AllArgsConstructor
public class RegistrarInicioTramo {

    private final ITramoRepository tramoRepository;

    //Este useCase NO recibe fechaActual ni estadoId
    //los toma del propio sistema
    @Transactional
    public Tramo execute (Integer tramoId){

        //Verifico que no son nulos los Id
        if(tramoId == null){throw new NullIdException("TramoId es null");}

        //Busco el tramo con el id y actualizo su estado
        Tramo tramo = obtenerTramoActualizado(tramoId);

        //Guardar y retornar
        return tramoRepository.update(tramo);
    }

    private  Tramo obtenerTramoActualizado(Integer tramoId) {
        //Tramo tramo = solicitud.getRuta().getTramos().get(tramoId);
        Optional<Tramo> tramoOpt = tramoRepository.findById(tramoId);
        if (tramoOpt.isEmpty()){
            throw new TramoNotFoundException(tramoId);
        }
        Tramo tramo = tramoOpt.get();

        //Setear FechaHoraInicio, obteniéndola del sistema
        tramo.setFechaHoraInicioReal(new Date());

        //Setear estado a EnViaje
        //Esto aplica para cualquier tipo de tramo cuando inicia
        tramo.setEstadoTramo(EstadoTramo.EnViaje);

        return tramo;
    }
}
