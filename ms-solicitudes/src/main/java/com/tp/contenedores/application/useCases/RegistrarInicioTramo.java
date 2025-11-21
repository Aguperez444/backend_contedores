package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.IContenedorRepository;
import com.tp.contenedores.application.ports.ISolicitudRepository;
import com.tp.contenedores.application.ports.ITramoRepository;
import com.tp.contenedores.domain.exceptions.NullIdException;
import com.tp.contenedores.domain.exceptions.SolicitudNotFoundException;
import com.tp.contenedores.domain.exceptions.TramoNotFoundException;
import com.tp.contenedores.domain.models.*;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.Optional;

@Service
@AllArgsConstructor
public class RegistrarInicioTramo {

    private final ITramoRepository tramoRepository;
    private final ISolicitudRepository solicitudRepository;
    private final IContenedorRepository contenedorRepository;

    //Este useCase NO recibe fechaActual ni estadoId
    //los toma del propio sistema
    @Transactional
    public Tramo execute (Integer tramoId, Integer solicitudId){

        //Verifico que no son nulos los Id
        if (solicitudId == null ){throw new NullIdException("SolicitudId es null");}
        if(tramoId == null){throw new NullIdException("TramoId es null");}

        //Busco el tramo con el ID y actualizo su estado
        Tramo tramo = obtenerTramoActualizado(tramoId);

        // tod_o lo que implica actualizar el cambioEstado del contenedor
        actualizarCambioEstadoContenedor(solicitudId);

        //Guardar y retornar
        return tramoRepository.update(tramo);
    }

    private void actualizarCambioEstadoContenedor(Integer solicitudId) {
        Solicitud solicitud = this.solicitudRepository.findById(solicitudId).orElseThrow(() -> new SolicitudNotFoundException(solicitudId));

        // obtener el contenedor de la solicitud
        Contenedor contenedor = solicitud.getContenedor();

        //Actualizar el cambioEstado del contenedor
        for (CambioEstadoContenedor cambioEstado : contenedor.getCambioEstadoContenedor()) {
            if (cambioEstado.getFechaFin() == null){
                cambioEstado.setFechaFin(new Date());
            }
        }

        // crear el cambioEstado en viaje para el contenedor
        CambioEstadoContenedor cambioEstadoViaje = new CambioEstadoContenedor(null, new Date(), null, EstadoContenedor.EnViaje);

        // asignarle el nuevo cambioEstado al contenedor
        contenedor.getCambioEstadoContenedor().add(cambioEstadoViaje);

        // Actualizar el contenedor
        contenedorRepository.update(contenedor);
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
