package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ICambioEstadoContenedorRepository;
import com.tp.contenedores.application.ports.IContenedorRepository;
import com.tp.contenedores.application.ports.IEstadoContenedorRepository;
import com.tp.contenedores.domain.models.CambioEstadoContenedor;
import com.tp.contenedores.domain.models.Contenedor;
import com.tp.contenedores.domain.models.EstadoContenedor;
import com.tp.contenedores.infrastructure.database.JPAHibernate.repositories.CambioEstadoContenedorRepositoryImpl;
import com.tp.contenedores.infrastructure.database.JPAHibernate.repositories.ContenedorRepositoryImpl;
import com.tp.contenedores.infrastructure.database.JPAHibernate.repositories.EstadoContenedorRepositoryImpl;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class CreateContenedor {
    private final IContenedorRepository contenedorRepository;
    private final ICambioEstadoContenedorRepository cambioEstadoContenedorRepository;
    private final IEstadoContenedorRepository estadoContenedorRepository;
    private CreateContenedor(IContenedorRepository contenedorRepositoryImpl,
                             ICambioEstadoContenedorRepository cambioEstadoContenedorRepositoryImpl,
                             IEstadoContenedorRepository estadoContenedorRepositoryImpl){
        this.contenedorRepository = contenedorRepositoryImpl;
        this.cambioEstadoContenedorRepository = cambioEstadoContenedorRepositoryImpl;
        this.estadoContenedorRepository = estadoContenedorRepositoryImpl;
    }

    /*
    * Estado: Creado - EnViaje - EnDeposito - Entregado
    */

    public Contenedor createNewContenedor(double pesoToneladas, double volumenLts){
        //Crear estado
        EstadoContenedor estado = estadoContenedorRepository.createNew(new EstadoContenedor(null, "Creado"));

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
