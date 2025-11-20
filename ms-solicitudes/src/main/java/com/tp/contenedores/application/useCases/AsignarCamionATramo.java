package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.IMSCamionesAdapter;
import com.tp.contenedores.application.ports.ITramoRepository;
import com.tp.contenedores.domain.exceptions.CamionNotFoundException;
import com.tp.contenedores.domain.exceptions.NullIdException;
import com.tp.contenedores.domain.exceptions.TramoNotFoundException;
import com.tp.contenedores.domain.models.Tramo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@AllArgsConstructor
public class AsignarCamionATramo {

    private final ITramoRepository tramoRepository;
    private final IMSCamionesAdapter msCamionesAdapter;


    @Transactional
    public Tramo execute(Integer tramoId, Integer camionId) {

        // Validar que los parámetros no sean nulos
        if (tramoId == null) {throw new NullIdException("tramoId es null");}
        if (camionId == null) {throw new NullIdException("camionId es null");}

        // Buscar el tramo directamente por su ID
        Optional<Tramo> tramoOpt = tramoRepository.findById(tramoId);
        if (tramoOpt.isEmpty()) {
            throw new TramoNotFoundException(tramoId);
        }
        Tramo tramo = tramoOpt.get();

        // Validar que el camión existe en MS camiones

        Boolean existeCamion = msCamionesAdapter.existsCamion(camionId);

        if (!existeCamion) {
            throw new CamionNotFoundException(camionId);
        }


        // Setear camión en tramo
        tramo.setCamionId(camionId);

        // Guardar y retornar
        return this.tramoRepository.update(tramo);
    }
}
