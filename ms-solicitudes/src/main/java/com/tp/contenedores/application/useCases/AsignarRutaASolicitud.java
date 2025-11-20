package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ISolicitudRepository;
import com.tp.contenedores.domain.exceptions.SolicitudNotFoundException;
import com.tp.contenedores.domain.models.Ruta;
import com.tp.contenedores.domain.models.Solicitud;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
@AllArgsConstructor
public class AsignarRutaASolicitud {

    private final ISolicitudRepository solicitudRepositoryImpl;


    @Transactional
    public Solicitud execute(Integer solicitudId, Ruta ruta){

        if(ruta == null){throw new NullPointerException("ruta es null");}

        //Busco la solicitud con el id
        Optional<Solicitud> solicitud = solicitudRepositoryImpl.findById(solicitudId);
        if (solicitud.isEmpty()){throw new SolicitudNotFoundException(solicitudId);}
        Solicitud solicitudActualizada = solicitud.get();

        //Asigno la ruta a la solicitud
        solicitudActualizada.setRuta(ruta);

        //Retorno la solicitud actualizada
        return solicitudRepositoryImpl.update(solicitudActualizada);

    }
}
