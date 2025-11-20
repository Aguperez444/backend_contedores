package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ITramoRepository;
import com.tp.contenedores.domain.exceptions.TramoNotFoundException;
import com.tp.contenedores.domain.models.EstadoTramo;
import com.tp.contenedores.domain.models.TipoTramo;
import com.tp.contenedores.domain.models.Tramo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.Optional;

@Service
@AllArgsConstructor
public class RegistrarFinTramo {

    private final ITramoRepository tramoRepository;

    //este useCase NO recibe fechaActual ni estadiId
    //los toma del propio sistema
    @Transactional
    public Tramo execute (Integer tramoId){

        //buscar tramo
        Optional<Tramo> tramoOpt = this.tramoRepository.findById(tramoId);
        Tramo tramo = tramoOpt.orElseThrow(() -> new TramoNotFoundException(tramoId));

        //setear estado
        //solo si es de tipo algo-DESTINO, cambia a Realizado
        if (tramo.getTipoTramo() == TipoTramo.OrigenDestino ||
                tramo.getTipoTramo() == TipoTramo.DepositoDestino ){
            tramo.setEstadoTramo(EstadoTramo.Realizado);

            //TODO aca deberia CalcularCostoTotalEntrega
        }

        //setear FechaHoraInicio, obteniendola del sistema
        tramo.setFechaHoraInicioReal(new Date());

        //guardar y retornar
        return this.tramoRepository.update(tramo);
    }
}