package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ITramoRepository;
import com.tp.contenedores.domain.exceptions.SolicitudNotFoundException;
import com.tp.contenedores.domain.exceptions.TramoNotFoundException;
import com.tp.contenedores.domain.models.EstadoTramo;
import com.tp.contenedores.domain.models.Solicitud;
import com.tp.contenedores.domain.models.Tramo;
import com.tp.contenedores.infrastructure.database.JPAHibernate.repositories.SolicitudRepositoryImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

@Service
public class RegistrarInicioTramo {

    private final ITramoRepository tramoRepository;
    private final SolicitudRepositoryImpl solicitudRepositoryImpl;

    public RegistrarInicioTramo(ITramoRepository tramoRepository, SolicitudRepositoryImpl solicitudRepositoryImpl){
        this.tramoRepository = tramoRepository;
        this.solicitudRepositoryImpl = solicitudRepositoryImpl;
    }

    //Este useCase NO recibe fechaActual ni estadoId
    //los toma del propio sistema
    @Transactional
    public Tramo execute (Integer solicitudId, Integer tramoId){

        //Verifico que no son nulos
        if(solicitudId == null || tramoId == null){
            throw new NullPointerException("SolicitudId o tramoId es null");
        }

        //Busco la solicitud con el id
        Solicitud solicitud = solicitudRepositoryImpl.findById(solicitudId)
                .orElseThrow(() -> new SolicitudNotFoundException(solicitudId));

        //Busco el tramo con el id y actualizo su estado
        Tramo tramo = getTramo(tramoId, solicitud);

        //Guardar y retornar
        return tramoRepository.update(tramo);
    }

    private static Tramo getTramo(Integer tramoId, Solicitud solicitud) {
        Tramo tramo = solicitud.getRuta().getTramos().get(tramoId);
        if (tramo == null){
            throw new TramoNotFoundException(tramoId);
        }

        //Setear FechaHoraInicio, obteniéndola del sistema
        tramo.setFechaHoraInicioReal(new Date());

        //Setear estado a EnViaje
        //Esto aplica para cualquier tipo de tramo cuando inicia
        tramo.setEstadoTramo(EstadoTramo.EnViaje);

        return tramo;
    }
}
