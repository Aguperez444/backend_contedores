package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.IContenedorRepository;
import com.tp.contenedores.domain.models.CambioEstadoContenedor;
import com.tp.contenedores.domain.models.Contenedor;
import com.tp.contenedores.domain.models.EstadoContenedor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class CreateContenedor {
    private final IContenedorRepository contenedorRepository;
    private CreateContenedor(IContenedorRepository contenedorRepositoryImpl) {
        this.contenedorRepository = contenedorRepositoryImpl;
    }
    /*
    * Estado: Creado - EnViaje - EnDeposito - Entregado
    */

    public Contenedor createNewContenedor(double pesoToneladas, double volumenLts){
        //Buscar estado creado
        EstadoContenedor estado = EstadoContenedor.Creado;
        //Crear cambio estado
        Date fechaActual = new Date();
        CambioEstadoContenedor cambioEstado = new CambioEstadoContenedor(null, fechaActual, null, estado);

        //Crear contenedor
        List<CambioEstadoContenedor> cambiosEstado = new ArrayList<>();
        cambiosEstado.add(cambioEstado);
        Contenedor contenedor = new Contenedor(null, pesoToneladas, volumenLts, cambiosEstado);

        //Devolver contenedor
        return contenedorRepository.createNew(contenedor);
    }
}
