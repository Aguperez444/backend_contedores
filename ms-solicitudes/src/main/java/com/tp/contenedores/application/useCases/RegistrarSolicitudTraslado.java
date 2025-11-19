package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ISolicitudRepository;
import com.tp.contenedores.domain.exceptions.NullIdException;
import com.tp.contenedores.domain.models.*;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
@AllArgsConstructor
public class RegistrarSolicitudTraslado {

    private final ISolicitudRepository solicitudRepository;
    private final CreateContenedor createContenedor;
    private final QueryCliente queryCliente;
    private final CreateCliente createCliente;
    private final QueryEstadoSolicitud queryEstadoSolicitud;

    /* ENUNCIADO
    Registrar una nueva solicitud de transporte de contenedor. (Cliente)
    . La solicitud incluye la creación del contenedor con su identificación única
    . La solicitud incluye el registro del cliente si no existe previamente
    . Las solicitudes deben registrar un estado,
        por ejemplo: [borrador - programada - en tránsito - entregada]
    */

    public Solicitud execute(
            Cliente cliente,
            double pesoContenedor,
            double volumenContenedor
    ){
        //crear nuevo Contenedor
        Contenedor nuevoContenedor = createContenedor.execute(pesoContenedor,volumenContenedor);

        boolean clienteExiste = false;
        Cliente nuevoCliente;

        // comprobar si el cliente existe
        try {
            clienteExiste = (queryCliente.findById(cliente.getClienteId()) != null);
        }
        catch (NullIdException n){
            //TODO printear el mensaje o seguir pasando la exeption para arriba?
            System.out.println(n.getMessage());
        }

        // si no existe, lo crea (llamando al servicio CreateCliente)
        if (!clienteExiste){
            nuevoCliente = createCliente.execute(
                    cliente.getNombre(),
                    cliente.getApellido(),
                    cliente.getEmail(),
                    cliente.getTelefono(),
                    cliente.getCiudad().getCiudadId(),
                    cliente.getCalle(),
                    cliente.getAltura(),
                    cliente.getUserId()
            );
        }
        else {nuevoCliente = cliente;}

        //TODO cargar de DB un estado inicial de solicitud ¿cual es el estado inicial?
        //cargar Estado de DB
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

        //TODO calcular ruta conectando con Maps
        //calcular la ruta
        Solicitud nuevaSolicitud = createSolicitud(nuevoContenedor, nuevoCliente, cambiosEstado);

        //Devolver
        return solicitudRepository.createNew(nuevaSolicitud);
    }

    private Solicitud createSolicitud(Contenedor nuevoContenedor, Cliente nuevoCliente, List<CambioEstadoSolicitud> cambiosEstado) {
        Ruta ruta = null;

        //TODO calcular ¿como? teniendo la ruta definida
        //calcular costo y tiempoEstimados
        double costoEstimado = 0;
        String tiempoEstimado = "";

        //crear la Solicitud
        return new Solicitud(
                null,
                nuevoContenedor,
                nuevoCliente,
                cambiosEstado,
                ruta,
                costoEstimado,
                0,
                tiempoEstimado,
                null
        );
    }

}
