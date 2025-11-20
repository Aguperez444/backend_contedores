package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ISolicitudRepository;
import com.tp.contenedores.application.ports.ITramoRepository;
import com.tp.contenedores.domain.exceptions.SolicitudNotFoundException;
import com.tp.contenedores.domain.exceptions.TramoNotFoundException;
import com.tp.contenedores.domain.models.Solicitud;
import com.tp.contenedores.domain.models.Tramo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class AsignarCamionATramo {

    private final ITramoRepository tramoRepository;

    public AsignarCamionATramo(ITramoRepository tramoRepository) {
        this.tramoRepository = tramoRepository;
    }

    @Transactional
    public Tramo execute(Integer tramoId, Integer camionId) {

        // Validar que los parámetros no sean nulos
        if (tramoId == null || camionId == null) {
            throw new IllegalArgumentException("SolicitudId, tramoId y camionId no pueden ser nulos");
        }

        // Buscar el tramo directamente por su ID
        Optional<Tramo> tramoOpt = tramoRepository.findById(tramoId);
        if (tramoOpt.isEmpty()) {
            throw new TramoNotFoundException(tramoId);
        }
        Tramo tramo = tramoOpt.get();

        // TODO: Validar que el camión existe en MS camiones mediante llamada REST
        // Usar RestTemplate
        //CamionDTO camion = camionServiceClient.getCamionById(camionId);
        //if (camion == null) throw new CamionNotFoundException(camionId);

        // Setear camión en tramo
        tramo.setCamionId(camionId);

        // Guardar y retornar
        return this.tramoRepository.update(tramo);
    }
}
