package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.IContenedorRepository;
import com.tp.contenedores.application.ports.ISolicitudRepository;
import com.tp.contenedores.domain.models.*;
import com.tp.contenedores.infrastructure.web.DTO.response.ContenedorEstadoUbicacionResponse;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
@AllArgsConstructor
public class ConsultarContenedoresPendientesDeEntrega {

    private final IContenedorRepository contenedorRepository;
    private final ISolicitudRepository solicitudRepository;

    public List<ContenedorEstadoUbicacionResponse> execute(){

        List<Contenedor> contenedorList = contenedorRepository.findAll();
        List<Contenedor> contenedoresPendientesDeEntrega = new ArrayList<>();
        List<EstadoContenedor> estadosContenedoresPendientes = new ArrayList<>();
        List<GeoLocalizacion> geoLocalizaciones = new ArrayList<>();

        for (Contenedor contenedor : contenedorList) {

            for (CambioEstadoContenedor cambioEstadoContenedor : contenedor.getCambioEstadoContenedor()){
                if (cambioEstadoContenedor.getFechaFin() != null){
                    if (cambioEstadoContenedor.getEstadoContenedor() != EstadoContenedor.Entregado) {
                        contenedoresPendientesDeEntrega.add(contenedor);
                        estadosContenedoresPendientes.add(cambioEstadoContenedor.getEstadoContenedor());
                    }
                }
            }

        }

        // obtener ubicación de los contenedores pendientes de entrega



        for (Contenedor contenedor : contenedoresPendientesDeEntrega) {
            Solicitud solicitudDelContenedor = solicitudRepository.findByContenedor(contenedor.getContenedorId());

            Ruta rutaDelContenedor = solicitudDelContenedor.getRuta();

            List<Tramo> tramos = rutaDelContenedor.getTramos();

            // asegurarnos que los tramos están ordenados correctamente
            tramos.sort(Comparator.comparingInt(Tramo::getOrden));

            for (Tramo tramo : tramos) {
                //buscamos el tramo que estaría en curso o proximo pendiente
                if (tramo.getFechaHoraFinReal() == null){
                    // tanto si el tramo está en curso, como si no comenzó, su última localización conocida
                    // es el punto de origen del tramo
                    geoLocalizaciones.add(tramo.getOrigen());
                    // una vez ya encontré el más actual no me vale la pena seguir viendo el resto de tramos
                    break;
                }


            }
        }

        return getContenedorEstadoUbicacionResponses(contenedoresPendientesDeEntrega, estadosContenedoresPendientes, geoLocalizaciones);

    }

    private List<ContenedorEstadoUbicacionResponse> getContenedorEstadoUbicacionResponses(List<Contenedor> contenedoresPendientesDeEntrega, List<EstadoContenedor> estadosContenedoresPendientes, List<GeoLocalizacion> geoLocalizaciones) {
        List<ContenedorEstadoUbicacionResponse> respuesta = new ArrayList<>();

        for (int i = 0; i < contenedoresPendientesDeEntrega.size(); i++) {
            Contenedor contenedor = contenedoresPendientesDeEntrega.get(i);
            EstadoContenedor estadoContenedor = estadosContenedoresPendientes.get(i);
            GeoLocalizacion geoLocalizacion = geoLocalizaciones.get(i);

            ContenedorEstadoUbicacionResponse newResponse = new ContenedorEstadoUbicacionResponse(estadoContenedor, geoLocalizacion, contenedor);

            respuesta.add(newResponse);
        }
        return respuesta;
    }

}
