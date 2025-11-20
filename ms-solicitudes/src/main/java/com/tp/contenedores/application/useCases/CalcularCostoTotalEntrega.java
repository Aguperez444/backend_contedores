package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ISolicitudRepository;
import com.tp.contenedores.domain.exceptions.SolicitudNotFoundException;
import com.tp.contenedores.domain.models.*;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
@AllArgsConstructor
public class CalcularCostoTotalEntrega {
    private final ISolicitudRepository solicitudRepository;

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

        //Busco la solicitud con el id
        Solicitud solicitud = solicitudRepository.findById(solicitudId).orElseThrow(() -> new SolicitudNotFoundException(solicitudId));

        // Calculamos el costo total de la entrega
        Double costoTotal = calculateCostoRealRuta(solicitud);

        // asignamos el costo a la ruta
        solicitud.getRuta().setCostoReal(costoTotal);

        // asignamos el costo a la solicitud // TODO revisar esto?, no creo que esté bien que la solicitud
        // TODO tenga duplicado el costo de la ruta, pero anda a saber.
        solicitud.setCostoReal(costoTotal);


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

        // actualizar la solicitud y tod_o lo que arrastre
        solicitudRepository.update(solicitud);


        return costoTotal;
    }

    private Double calculateCostoRealRuta(Solicitud solicitud){

        Ruta ruta = solicitud.getRuta();

        List<Tramo> tramos = ruta.getTramos();

        Double costoTotal = 0.0;

        for (int i=0; i < tramos.size(); i++) {
            Tramo tramoActual = tramos.get(i);


            // sumar el costo real de cada tramo, esto implica, el costo por el recorrido real de cada tramo,
            // el costo de la tarifa base basándose en el peso y volumen del contenedor y el costo por gestion
            // de cada tramo
            costoTotal += tramoActual.getCostoReal();

            // ahora toca calcular el costo por las estadías en los depósitos

            // si estamos en el primer tramo entonces no tiene sentido intentar calcular un tiempo de estadía
            if (i==0){
                costoTotal += 0;
            }
            else{
                Tramo tramoAnterior = tramos.get(i - 1);
                double costoEstadiaPorHora = tramoActual.getDepositoOrigen().getCostoEstadia();

                // obtenemos las fechas de fin del tramo anterior y el inicio del tramo actual
                long horasTranscurridas = getHorasTranscurridas(tramoAnterior, tramoActual);

                // acumulamos el costo de la estadía en ese depósito
                costoTotal += horasTranscurridas * costoEstadiaPorHora;
            }
        }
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