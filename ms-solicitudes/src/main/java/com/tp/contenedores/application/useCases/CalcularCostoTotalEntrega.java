package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ISolicitudRepository;
import com.tp.contenedores.domain.exceptions.SolicitudNotFoundException;
import com.tp.contenedores.domain.models.Solicitud;
import com.tp.contenedores.domain.models.Tramo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class CalcularCostoTotalEntrega {
    private final ISolicitudRepository solicitudRepository;

    /*
    Calcular el costo total de la entrega, incluyendo:
    . Recorrido total (distancia entre origen → depósitos y depósitos → destino)
    . Peso y volumen del contenedor
    . Estadía en depósitos (calculada a partir de la diferencia
        entre fechas reales de entrada y salida
        del tramo correspondiente)
    */

    @Transactional
    public Double execute (Integer solicitudId){

        //buscar solicitud
        Optional<Solicitud> solicitudOpt = this.solicitudRepository.findById(solicitudId);
        Solicitud solicitud = solicitudOpt.orElseThrow(() -> new SolicitudNotFoundException(solicitudId));

        //obtener datos de contenedor
        Double pesoContenedorTon = solicitud.getContenedor().getPesoToneladas();
        Double volumenContenedorLts = solicitud.getContenedor().getVolumenLts();

        //obtener tramos
        List<Tramo> listaTramos = solicitud.getRuta().getTramos();


        // TODO FALTA TERMINAR

        return 0.0;
    }
}