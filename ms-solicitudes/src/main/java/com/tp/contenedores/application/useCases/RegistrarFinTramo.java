package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.IMSCamionesAdapter;
import com.tp.contenedores.application.ports.ITramoRepository;
import com.tp.contenedores.domain.exceptions.NullIdException;
import com.tp.contenedores.domain.exceptions.TramoNotFoundException;
import com.tp.contenedores.domain.models.EstadoTramo;
import com.tp.contenedores.domain.models.TipoTramo;
import com.tp.contenedores.domain.models.Tramo;
import com.tp.contenedores.infrastructure.web.DTO.response.MSCamiones.CamionResponse;
import com.tp.contenedores.infrastructure.web.DTO.response.MSCamiones.TarifaBaseResponse;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.Optional;

@Service
@AllArgsConstructor
public class RegistrarFinTramo {

    private final ITramoRepository tramoRepository;
    private final CalcularCostoTotalEntrega calcularCostoTotalEntrega;
    private final IMSCamionesAdapter msCamionesAdapter;

    //este useCase NO recibe fechaActual ni estadoId
    //los toma del propio sistema
    @Transactional
    public Tramo execute (Integer solicitudId, Integer tramoId, Double ltsConsumidos, Double DistanciaRecorridaKm){

        //Verifico que no son nulos
        if (solicitudId == null ){throw new NullIdException("SolicitudId es null");}
        if (tramoId == null){throw new NullIdException("TramoId es null");}

        //Busco el tramo con el ID y actualizar su estado y fechaFin real
        Tramo tramo = getTramo(tramoId);

        // calcular el costo real del tramo y asignárselo
        tramo.setCostoReal(calcularCostoRealTramo(DistanciaRecorridaKm, ltsConsumidos, tramo));

        //guardar
        Tramo tramoActualizado = tramoRepository.update(tramo);


        TipoTramo tipoTramo = tramoActualizado.getTipoTramo();


        // si es del tipo origenDestino o DepositoDestino, entonces significa que ya se completó la ruta entera
        // esto implica realizar los cálculos del tiempo real y del costo real de la solicitud
        if (tipoTramo == TipoTramo.OrigenDestino || tipoTramo == TipoTramo.DepositoDestino){
            calcularCostoTotalEntrega.execute(solicitudId);
        }
        return tramoActualizado;
    }

    private Tramo getTramo(Integer tramoId) {
        //Tramo tramo = solicitud.getRuta().getTramos().get(tramoId);

        // busco el tramo en la BDD
        Optional<Tramo> tramoOpt = tramoRepository.findById(tramoId);
        if (tramoOpt.isEmpty()){throw new TramoNotFoundException(tramoId);}
        Tramo tramo = tramoOpt.get();

        // setear FechaHoraFin, obteniéndola del sistema
        tramo.setFechaHoraFinReal(new Date());

        // setear estado
        tramo.setEstadoTramo(EstadoTramo.Realizado);

        return tramo;
}


    private Double calcularCostoRealTramo(Double distanciaRecorridaKm, Double ltsConsumidos, Tramo tramo){

        TarifaBaseResponse tarifaBase = msCamionesAdapter.findTarifaBaseById(tramo.getTarifaId());

        CamionResponse camion = msCamionesAdapter.findCamionById(tramo.getCamionId());

        Double costoReal = 0.0;

        costoReal += distanciaRecorridaKm * camion.getCostoBasePorKm();
        costoReal += ltsConsumidos * tarifaBase.getCostoLitros();
        costoReal += tarifaBase.getCostoGestionTramo();

        return costoReal;
    }

}