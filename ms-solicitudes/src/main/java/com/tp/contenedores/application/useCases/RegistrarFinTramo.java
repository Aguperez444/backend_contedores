package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ISolicitudRepository;
import com.tp.contenedores.application.ports.ITramoRepository;
import com.tp.contenedores.domain.exceptions.SolicitudNotFoundException;
import com.tp.contenedores.domain.exceptions.TramoNotFoundException;
import com.tp.contenedores.domain.models.EstadoTramo;
import com.tp.contenedores.domain.models.Solicitud;
import com.tp.contenedores.domain.models.TipoTramo;
import com.tp.contenedores.domain.models.Tramo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

@Service
public class RegistrarFinTramo {

    private final ITramoRepository tramoRepository;
    private final ISolicitudRepository solicitudRepositoryImpl;
    private final CalcularCostoTotalEntrega calcularCostoTotalEntrega;

    public RegistrarFinTramo(ITramoRepository tramoRepository,
                             ISolicitudRepository solicitudRepositoryImpl,
                             CalcularCostoTotalEntrega calcularCostoTotalEntrega){
        this.tramoRepository = tramoRepository;
        this.solicitudRepositoryImpl = solicitudRepositoryImpl;
        this.calcularCostoTotalEntrega = calcularCostoTotalEntrega;
    }

    //este useCase NO recibe fechaActual ni estadoId
    //los toma del propio sistema
    @Transactional
    public Tramo execute (Integer solicitudId, Integer tramoId){

        //Verifico que no son nulos
        if(solicitudId == null || tramoId == null){throw new NullPointerException("SolicitudId o tramoId es null");}

        //Busco la solicitud con el id
        Solicitud solicitud = solicitudRepositoryImpl.findById(solicitudId).orElseThrow(() -> new SolicitudNotFoundException(solicitudId));

        //Busco el tramo con el id
        Tramo tramo = getTramo(tramoId, solicitud);

        //guardar y retornar
        Tramo tramoActualizado = tramoRepository.update(tramo);

        //Si es el último tramo (llega a destino), calcular costo total
        if (tramo.getTipoTramo() == TipoTramo.OrigenDestino ||
            tramo.getTipoTramo() == TipoTramo.DepositoDestino) {
            calcularCostoTotalEntrega.execute(solicitudId);
        }

        return tramoActualizado;
    }

    private static Tramo getTramo(Integer tramoId, Solicitud solicitud) {
        Tramo tramo = solicitud.getRuta().getTramos().get(tramoId);
        if (tramo == null){throw new TramoNotFoundException(tramoId);}

        //setear FechaHoraFin, obteniendola del sistema
        tramo.setFechaHoraFinReal(new Date());

        //setear estado
        //solo si es de tipo algo-DESTINO, cambia a Realizado
        //si es de tipo Deposito-Deposito, cambia a Realizado (está en un depósito intermedio)
        if (tramo.getTipoTramo() == TipoTramo.OrigenDestino ||
                tramo.getTipoTramo() == TipoTramo.DepositoDestino ||
                tramo.getTipoTramo() == TipoTramo.DepositoDeposito ){
            tramo.setEstadoTramo(EstadoTramo.Realizado);
        } else if (tramo.getTipoTramo() == TipoTramo.OrigenDeposito) {
            // Si es de Origen a Depósito, el tramo está realizado (llegó al depósito)
            tramo.setEstadoTramo(EstadoTramo.Realizado);
        }

        return tramo;
}
}