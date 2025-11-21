package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.IMSCamionesAdapter;
import com.tp.contenedores.application.ports.ISolicitudRepository;
import com.tp.contenedores.application.ports.ITramoRepository;
import com.tp.contenedores.domain.exceptions.*;
import com.tp.contenedores.domain.models.Contenedor;
import com.tp.contenedores.domain.models.Solicitud;
import com.tp.contenedores.domain.models.Tramo;
import com.tp.contenedores.infrastructure.web.DTO.response.MSCamiones.CamionResponse;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@AllArgsConstructor
public class AsignarCamionATramo {

    private final ITramoRepository tramoRepository;
    private final IMSCamionesAdapter msCamionesAdapter;
    private final ISolicitudRepository solicitudRepository;


    @Transactional
    public Tramo execute(Integer solicitudID, Integer tramoId, Integer camionId) {

        // Validar que los parámetros no sean nulos
        if (solicitudID == null) {throw new NullIdException("solicitudId es null");}
        if (tramoId == null) {throw new NullIdException("tramoId es null");}
        if (camionId == null) {throw new NullIdException("camionId es null");}

        // buscar la solicitud con el id
        Solicitud solicitud = this.solicitudRepository.findById(solicitudID).orElseThrow(() -> new SolicitudNotFoundException(solicitudID));


        // Buscar el tramo directamente por su ID
        Tramo tramo = this.tramoRepository.findById(tramoId).orElseThrow(() -> new TramoNotFoundException(tramoId));

        // Validar que el camión existe en MS camiones
        CamionResponse camion = msCamionesAdapter.findCamionById(camionId);
        if (camion == null) {
            throw new CamionNotFoundException(camionId);
        }

        Contenedor contenedor = solicitud.getContenedor();

        // validar que el peso y volúmenes máximos soportados por el camion sean mayores que los del contenedor
        if (camion.getCapacidadMaxPesoToneladas() < contenedor.getPesoToneladas()) {
            throw new InvalidCamionException("El peso máximo del camión no es suficiente para el contenedor");
        }
        if (camion.getCapacidadMaxVolumenLts() < contenedor.getVolumenLts()) {
            throw new InvalidCamionException("El volumen máximo del camión no es suficiente para el contenedor");
        }

        // Setear camión en tramo
        tramo.setCamionId(camionId);

        // marcar el camión como ocupado en el ms-camiones
        msCamionesAdapter.pasarCamionAOcupado(camionId);

        // Guardar y retornar
        return this.tramoRepository.update(tramo);
    }
}
