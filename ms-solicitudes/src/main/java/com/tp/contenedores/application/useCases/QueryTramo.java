package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ISolicitudRepository;
import com.tp.contenedores.domain.exceptions.NullIdException;
import com.tp.contenedores.domain.exceptions.SolicitudNotFoundException;
import com.tp.contenedores.domain.models.Solicitud;
import com.tp.contenedores.domain.models.Tramo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class QueryTramo {

    private final ISolicitudRepository solicitudRepository;



    public List<Tramo> getTramosBySolicitud(Integer solicitudId){

        if (solicitudId == null){throw new NullIdException("solicitudId es null");}

        // buscar la solicitud por su id
        Solicitud solicitud = solicitudRepository.findById(solicitudId).orElseThrow(() -> new SolicitudNotFoundException(solicitudId));

        // obtener y retornar los tramos de la ruta de la solicitud
        return solicitud.getRuta().getTramos();
    }

}
