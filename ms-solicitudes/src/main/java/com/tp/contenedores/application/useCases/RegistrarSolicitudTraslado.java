package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ICiudadRepository;
import com.tp.contenedores.application.ports.IClienteRepository;
import com.tp.contenedores.application.ports.ISolicitudRepository;
import com.tp.contenedores.domain.exceptions.CiudadNotFoundException;
import com.tp.contenedores.domain.exceptions.ClienteNotFoundException;
import com.tp.contenedores.domain.exceptions.NullIdException;
import com.tp.contenedores.domain.models.*;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class RegistrarSolicitudTraslado {

    private final CreateContenedor createContenedor;
    private final QueryCliente queryCliente;
    private final QueryCiudades queryCiudades;
    private final ISolicitudRepository solicitudRepository;
    /* ENUNCIADO
    Registrar una nueva solicitud de transporte de contenedor. (Cliente)
    . La solicitud incluye la creación del contenedor con su identificación única
    . La solicitud incluye el registro del cliente si no existe previamente
    . Las solicitudes deben registrar un estado,
        por ejemplo: [borrador - programada - en tránsito - entregada]
    */

    public Solicitud execute(
           Integer clienteId, String nombre, String apellido, String email, String telefono,
            Integer ciudadId, String calle, String altura, String userId, Double pesoToneladas,
            Double volumenLts, Double latitudOrigen, Double longitudOrigen, Double latitudDestino, Double longitudDestino
    ){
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

        //Verificar si pasó id o no
        Cliente cliente;
        if (clienteId != null){
            //Si pasó ID, verifico si existe el cliente con es ID
            cliente = queryCliente.findById(clienteId);
            if (cliente == null){
                throw new ClienteNotFoundException(clienteId);
            }
        }else{
            //Busco la ciudad
            Ciudad ciudad = queryCiudades.findById(ciudadId).orElseThrow(()-> new CiudadNotFoundException(ciudadId));
            //Crear cliente
            cliente = new Cliente(null, nombre,apellido,email,telefono, ciudad, calle, altura, userId);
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
        Solicitud nuevaSolicitud = new Solicitud(null,nuevoContenedor, cliente, cambiosEstado,
                origen, destino, null,0.0,0.0,null,null);

        //Devolver la solicitud creada
        return solicitudRepository.createNew(nuevaSolicitud);
    }

}
