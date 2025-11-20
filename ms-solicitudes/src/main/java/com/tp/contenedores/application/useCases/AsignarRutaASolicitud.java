package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ISolicitudRepository;
import com.tp.contenedores.domain.exceptions.SolicitudNotFoundException;
import com.tp.contenedores.domain.models.Ruta;
import com.tp.contenedores.domain.models.Solicitud;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class AsignarRutaASolicitud {

    private final ISolicitudRepository solicitudRepositoryImpl;

    public AsignarRutaASolicitud(ISolicitudRepository solicitudRepositoryImpl){
        this.solicitudRepositoryImpl = solicitudRepositoryImpl;
    }

    @Transactional
    public Solicitud execute(Integer solicitudId, Ruta ruta){

        if(ruta == null){throw new NullPointerException("ruta es null");}

        //Busco la solicitud con el id
        Optional<Solicitud> solicitud = solicitudRepositoryImpl.findById(solicitudId);
        if (solicitud.isEmpty()){throw new SolicitudNotFoundException(solicitudId);}

        //Asigno la ruta a la solicitud
        Solicitud solicitudActualizada = solicitud.get();
        solicitudActualizada.setRuta(ruta);
        //Retorno la solicitud actualizada
        return solicitudRepositoryImpl.update(solicitudActualizada);

    }
}
