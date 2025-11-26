package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ISolicitudRepository;
import com.tp.contenedores.domain.exceptions.NullRutaException;
import com.tp.contenedores.domain.exceptions.RutaNotFoundException;
import com.tp.contenedores.domain.exceptions.SolicitudNotFoundException;
import com.tp.contenedores.domain.models.Ruta;
import com.tp.contenedores.domain.models.Solicitud;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
@AllArgsConstructor
public class AsignarRutaASolicitud {

    private final ISolicitudRepository solicitudRepositoryImpl;
    private static final Logger log =
            LoggerFactory.getLogger(AsignarRutaASolicitud.class);


    @Transactional
    public Solicitud execute(Integer solicitudId, Ruta ruta){
        log.info("Iniciando AsignarRutaASolicitud para solicitud id: {}", solicitudId);

        try {
            if(ruta == null){throw new NullRutaException("ruta es null");}

            //Busco la solicitud con el id
            Optional<Solicitud> solicitud = solicitudRepositoryImpl.findById(solicitudId);
            if (solicitud.isEmpty()){throw new SolicitudNotFoundException(solicitudId);}
            Solicitud solicitudActualizada = solicitud.get();

            //Asigno la ruta a la solicitud
            solicitudActualizada.setRuta(ruta);
            log.info("Ruta asignada correctamente a la solicitud");

            //Retorno la solicitud actualizada
            Solicitud resultado = solicitudRepositoryImpl.update(solicitudActualizada);
            log.info("Solicitud actualizada correctamente con id {}", resultado.getSolicitudId());

            return resultado;
        } catch (Exception e) {
            log.error("Error inesperado asignando ruta a solicitud ", e);
            throw e;
        }

    }
}
