package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ISolicitudRepository;
import com.tp.contenedores.domain.exceptions.SolicitudNotFoundException;
import com.tp.contenedores.domain.models.*;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
@AllArgsConstructor
public class CalcularCostoTotalEntrega {
    private final ISolicitudRepository solicitudRepository;
    private static final Logger log =
            LoggerFactory.getLogger(CalcularCostoTotalEntrega.class);

    /*
    Calcular el costo total de la entrega, incluyendo:
    . Recorrido total (distancia entre origen → depósitos y depósitos → destino) // todo LISTO
    . Peso y volumen del contenedor // todo LISTO
    . Estadía en depósitos (calculada a partir de la diferencia // TODO LISTO
        entre fechas reales de entrada y salida
        del tramo correspondiente)
    */

    @Transactional
    public Double execute (Integer solicitudId){
        log.info("Iniciando CalcularCostoTotalEntrega para solicitud id: {}", solicitudId);

        try {
            //Busco la solicitud con el id
            Solicitud solicitud = solicitudRepository.findById(solicitudId).orElseThrow(() -> new SolicitudNotFoundException(solicitudId));
            log.info("Solicitud encontrada. Calculando costo para ruta con {} tramos",
                    solicitud.getRuta() != null && solicitud.getRuta().getTramos() != null ?
                            solicitud.getRuta().getTramos().size() : 0);

            // Calculamos el costo total de la entrega
            Double costoTotal = calculateCostoRealRuta(solicitud);
            log.info("Costo total calculado: ${}", costoTotal);

            // asignamos el costo a la ruta
            solicitud.getRuta().setCostoReal(costoTotal);

            // asignamos el costo a la solicitud // TODO revisar esto?, no creo que esté bien que la solicitud
            // TODO tenga duplicado el costo de la ruta, pero anda a saber.
            solicitud.setCostoReal(costoTotal);
            log.info("Costo asignado a la ruta y solicitud");

            // realizar el cambio de estado para la solicitud, indicando que está entregada
            List<CambioEstadoSolicitud> cambiosEstado = solicitud.getCambioEstadoSolicitud();

            for (CambioEstadoSolicitud cambioEstado : cambiosEstado) {
                if (cambioEstado.getFechaFin() == null){
                    cambioEstado.setFechaFin(new Date());
                }
            }

            // crear el cambioEstado indicando que esta solicitud está entregada
            EstadoSolicitud estado_entregada = EstadoSolicitud.entregada;
            CambioEstadoSolicitud cambioEstado = new CambioEstadoSolicitud(null, new Date(), null, estado_entregada);

            // añadir el cambioEstado a la lista de cambios de estado
            cambiosEstado.add(cambioEstado);

            // actualizar la lista de cambios de estado de la solicitud
            solicitud.setCambioEstadoSolicitud(cambiosEstado);
            log.info("Estado de la solicitud cambiado a ENTREGADA");

            // actualizar la solicitud y tod_o lo que arrastre
            solicitudRepository.update(solicitud);
            log.info("Solicitud actualizada correctamente con costo final: ${}", costoTotal);

            return costoTotal;
        } catch (Exception e) {
            log.error("Error inesperado calculando costo total de entrega ", e);
            throw e;
        }
    }

    private Double calculateCostoRealRuta(Solicitud solicitud){
        log.info("Iniciando cálculo detallado de costos de ruta");

        Ruta ruta = solicitud.getRuta();

        List<Tramo> tramos = ruta.getTramos();

        Double costoTotal = 0.0;

        for (int i=0; i < tramos.size(); i++) {
            Tramo tramoActual = tramos.get(i);

            // sumar el costo real de cada tramo, esto implica, el costo por el recorrido real de cada tramo,
            // el costo de la tarifa base basándose en el peso y volumen del contenedor y el costo por gestion
            // de cada tramo
            Double costoTramo = tramoActual.getCostoReal();
            log.info("Tramo {}: costo del tramo = ${}", i + 1, costoTramo);
            costoTotal += costoTramo;

            // ahora toca calcular el costo por las estadías en los depósitos

            // si estamos en el primer tramo entonces no tiene sentido intentar calcular un tiempo de estadía
            if (i==0){
                log.info("Tramo {}: primer tramo, sin estadía en depósito", i + 1);
                costoTotal += 0;
            }
            else{
                Tramo tramoAnterior = tramos.get(i - 1);
                double costoEstadiaPorHora = tramoActual.getDepositoOrigen().getCostoEstadia();

                // obtenemos las fechas de fin del tramo anterior y el inicio del tramo actual
                long horasTranscurridas = getHorasTranscurridas(tramoAnterior, tramoActual);

                // acumulamos el costo de la estadía en ese depósito
                double costoEstadia = horasTranscurridas * costoEstadiaPorHora;
                log.info("Tramo {}: estadía en depósito = {} horas x ${}/hora = ${}",
                        i + 1, horasTranscurridas, costoEstadiaPorHora, costoEstadia);
                costoTotal += costoEstadia;
            }
            log.info("Tramo {}: costo acumulado hasta ahora = ${}", i + 1, costoTotal);
        }
        log.info("Cálculo de ruta finalizado. Costo total de todos los tramos y estadías: ${}", costoTotal);
        return costoTotal;

    }

    private static long getHorasTranscurridas(Tramo tramoAnterior, Tramo tramoActual) {
        Date fechaHoraFinTramoAnterior = tramoAnterior.getFechaHoraFinReal();
        Date fechaHoraInicioTramo = tramoActual.getFechaHoraInicioReal();

        // calculamos la diferencia de tiempo entre ambas fechas
        long tiempoTranscurridoMilisegundos = fechaHoraFinTramoAnterior.getTime() - fechaHoraInicioTramo.getTime();

        // convertimos el tiempo transcurrido en horas
        return tiempoTranscurridoMilisegundos / (1000 * 60 * 60);
    }
}