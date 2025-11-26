package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.IContenedorRepository;
import com.tp.contenedores.application.ports.IMSCamionesAdapter;
import com.tp.contenedores.application.ports.ISolicitudRepository;
import com.tp.contenedores.application.ports.ITramoRepository;
import com.tp.contenedores.domain.exceptions.NullIdException;
import com.tp.contenedores.domain.exceptions.SolicitudNotFoundException;
import com.tp.contenedores.domain.exceptions.TramoNotFoundException;
import com.tp.contenedores.domain.models.*;
import com.tp.contenedores.infrastructure.web.DTO.response.MSCamiones.CamionResponse;
import com.tp.contenedores.infrastructure.web.DTO.response.MSCamiones.TarifaBaseResponse;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
    private final ISolicitudRepository solicitudRepository;
    private final IContenedorRepository contenedorRepository;
    private static final Logger log =
            LoggerFactory.getLogger(RegistrarFinTramo.class);

    //este useCase NO recibe fechaActual ni estadoId
    //los toma del propio sistema
    @Transactional
    public Tramo execute (Integer solicitudId, Integer tramoId, Double ltsConsumidos, Double DistanciaRecorridaKm){
        log.info("Iniciando RegistrarFinTramo para solicitud id: {}, tramo id: {}", solicitudId, tramoId);
        log.info("Parámetros recibidos: distancia recorrida = {} km, litros consumidos = {} lts",
                DistanciaRecorridaKm, ltsConsumidos);

        try {
            //Verifico que no son nulos
            if (solicitudId == null ){throw new NullIdException("SolicitudId es null");}
            if (tramoId == null){throw new NullIdException("TramoId es null");}

            //Busco el tramo con el ID y actualizar su estado y fechaFin real
            Tramo tramo = getTramo(tramoId);

            // calcular el costo real del tramo y asignárselo
            Double costoRealTramo = calcularCostoRealTramo(DistanciaRecorridaKm, ltsConsumidos, tramo);
            tramo.setCostoReal(costoRealTramo);
            log.info("Costo real del tramo calculado: ${}", costoRealTramo);

            //guardar
            Tramo tramoActualizado = tramoRepository.update(tramo);
            log.info("Tramo actualizado con estado: {} y fecha fin: {}",
                    tramoActualizado.getEstadoTramo(), tramoActualizado.getFechaHoraFinReal());

            TipoTramo tipoTramo = tramoActualizado.getTipoTramo();
            log.info("Tipo de tramo: {}", tipoTramo);

            // si es del tipo origenDestino o DepositoDestino, entonces significa que ya se completó la ruta entera
            // esto implica realizar los cálculos del tiempo real y del costo real de la solicitud
            if (tipoTramo == TipoTramo.OrigenDestino || tipoTramo == TipoTramo.DepositoDestino){
                log.info("Tramo final detectado. Calculando costo total de la entrega");
                calcularCostoTotalEntrega.execute(solicitudId);
                actualizarCambioEstadoContenedor(solicitudId, EstadoContenedor.Entregado);
                log.info("Entrega completada. Contenedor marcado como ENTREGADO");
            }else if (tipoTramo == TipoTramo.OrigenDeposito || tipoTramo == TipoTramo.DepositoDeposito){
                log.info("Tramo intermedio finalizado. Contenedor en depósito");
                actualizarCambioEstadoContenedor(solicitudId, EstadoContenedor.EnDeposito);
            }

            // marcar el camión como liberado en el MS-Camiones
            msCamionesAdapter.pasarCamionADisponible(tramoActualizado.getCamionId());
            log.info("Camión id: {} marcado como DISPONIBLE", tramoActualizado.getCamionId());

            log.info("Fin de tramo registrado correctamente para tramo id: {}", tramoId);
            return tramoActualizado;
        } catch (Exception e) {
            log.error("Error inesperado registrando fin de tramo ", e);
            throw e;
        }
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
        log.info("Calculando costo real del tramo");

        TarifaBaseResponse tarifaBase = msCamionesAdapter.findTarifaBaseById(tramo.getTarifaId());
        log.info("Tarifa base obtenida - costo por litro: ${}, costo gestión tramo: ${}",
                tarifaBase.getCostoLitros(), tarifaBase.getCostoGestionTramo());

        CamionResponse camion = msCamionesAdapter.findCamionById(tramo.getCamionId());
        log.info("Camión obtenido - costo base por km: ${}", camion.getCostoBasePorKm());

        Double costoReal = 0.0;

        double costoPorDistancia = distanciaRecorridaKm * camion.getCostoBasePorKm();
        costoReal += costoPorDistancia;
        log.info("Costo por distancia: {} km x ${}/km = ${}",
                distanciaRecorridaKm, camion.getCostoBasePorKm(), costoPorDistancia);

        double costoPorCombustible = ltsConsumidos * tarifaBase.getCostoLitros();
        costoReal += costoPorCombustible;
        log.info("Costo por combustible: {} lts x ${}/lt = ${}",
                ltsConsumidos, tarifaBase.getCostoLitros(), costoPorCombustible);

        costoReal += tarifaBase.getCostoGestionTramo();
        log.info("Costo gestión tramo: ${}", tarifaBase.getCostoGestionTramo());

        log.info("Costo real total del tramo: ${}", costoReal);
        return costoReal;
    }

    private void actualizarCambioEstadoContenedor(Integer solicitudId, EstadoContenedor estadoContenedor) {
        log.info("Actualizando estado del contenedor para solicitud id: {} a estado: {}",
                solicitudId, estadoContenedor);

        Solicitud solicitud = this.solicitudRepository.findById(solicitudId).orElseThrow(() -> new SolicitudNotFoundException(solicitudId));

        // obtener el contenedor de la solicitud
        Contenedor contenedor = solicitud.getContenedor();
        log.info("Contenedor encontrado con id: {}", contenedor.getContenedorId());

        //Actualizar el cambioEstado del contenedor
        int estadosFinalizados = 0;
        for (CambioEstadoContenedor cambioEstado : contenedor.getCambioEstadoContenedor()) {
            if (cambioEstado.getFechaFin() == null){
                cambioEstado.setFechaFin(new Date());
                estadosFinalizados++;
            }
        }
        log.info("Estados de contenedor finalizados: {}", estadosFinalizados);

        // crear el cambioEstado en viaje para el contenedor
        CambioEstadoContenedor cambioEstadoViaje = new CambioEstadoContenedor(null, new Date(), null, estadoContenedor);

        // asignarle el nuevo cambioEstado al contenedor
        contenedor.getCambioEstadoContenedor().add(cambioEstadoViaje);
        log.info("Nuevo estado del contenedor: {}", estadoContenedor);

        // Actualizar el contenedor
        contenedorRepository.update(contenedor);
        log.info("Contenedor actualizado correctamente");
    }

}