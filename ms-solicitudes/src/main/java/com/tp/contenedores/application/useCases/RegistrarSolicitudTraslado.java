package com.tp.contenedores.application.useCases;


import com.tp.contenedores.application.ports.ISolicitudRepository;
import com.tp.contenedores.domain.exceptions.CiudadNotFoundException;
import com.tp.contenedores.domain.exceptions.ClienteNotFoundException;
import com.tp.contenedores.domain.models.*;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


@Service
@AllArgsConstructor
public class RegistrarSolicitudTraslado {

    private final QueryCliente queryCliente;
    private final QueryCiudades queryCiudades;
    private final ISolicitudRepository solicitudRepository;
    private static final Logger log =
            LoggerFactory.getLogger(RegistrarSolicitudTraslado.class);


    public Solicitud execute(
           Integer clienteId, String nombre, String apellido, String email, String telefono,
            Integer ciudadId, String calle, String altura, String userId, Double pesoToneladas,
            Double volumenLts, Double latitudOrigen, Double longitudOrigen, Double latitudDestino, Double longitudDestino
    ){
        log.info("Iniciando CrearSolicitudUseCase para cliente nombre: {} {}, contenedor de peso: {} y volumen: {} " +
                        "origen: {} {} destino: {} {}",
                nombre, apellido, pesoToneladas, volumenLts, latitudOrigen,
                longitudOrigen, latitudDestino, longitudDestino);

        try {
            //Crear el origen y el destino
            GeoLocalizacion origen = new GeoLocalizacion(null, latitudOrigen, longitudOrigen);
            GeoLocalizacion destino = new GeoLocalizacion(null, latitudDestino, longitudDestino);

            //crear nuevo Contenedor (sin persistir todavía, se persistirá en cascada)
            EstadoContenedor estadoContenedor = EstadoContenedor.Creado;
            Date fechaActual = new Date();
            CambioEstadoContenedor cambioEstadoContenedor = new CambioEstadoContenedor(null, fechaActual, null, estadoContenedor);
            List<CambioEstadoContenedor> cambiosEstadoContenedor = new ArrayList<>();
            cambiosEstadoContenedor.add(cambioEstadoContenedor);
            Contenedor nuevoContenedor = new Contenedor(null, pesoToneladas, volumenLts, cambiosEstadoContenedor);
            log.info("Contenedor creado correctamente");

            //Verificar si pasó id o no
            Cliente cliente;
            if (clienteId != null) {
                //Si pasó ID, verifico si existe el cliente con es ID
                cliente = queryCliente.findById(clienteId);
                if (cliente == null) {
                    throw new ClienteNotFoundException(clienteId);
                }
            } else {
                //Busco la ciudad
                Ciudad ciudad = queryCiudades.findById(ciudadId).orElseThrow(() -> new CiudadNotFoundException(ciudadId));
                //Crear cliente
                cliente = new Cliente(null, nombre, apellido, email, telefono, ciudad, calle, altura, userId);
                log.info("Cliente registrado correctamente");
            }

            //Setear estado
            EstadoSolicitud estadoSolicitud = EstadoSolicitud.borrador;

            //crear CambioEstado
            List<CambioEstadoSolicitud> cambiosEstado = new ArrayList<>();
            cambiosEstado.add(
                    new CambioEstadoSolicitud(
                            null,
                            new Date(),
                            null,
                            estadoSolicitud
                    )
            );
            //Crear nueva Solicitud
            Solicitud nuevaSolicitud = new Solicitud(null, nuevoContenedor, cliente, cambiosEstado,
                    origen, destino, null, 0.0, 0.0, null, null);

            //Devolver la solicitud creada
            Solicitud solicitud = solicitudRepository.createNew(nuevaSolicitud);

            log.info("Solicitud registrada correctamente con id {}", solicitud.getSolicitudId());

            return solicitud;
        }catch (Exception e){
            log.error("Error inesperado creando solicitud ", e);
            throw e;
        }
    }

}
