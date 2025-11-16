package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.IEstadoSolicitudRepository;
import com.tp.contenedores.domain.exceptions.NullIdException;
import com.tp.contenedores.domain.exceptions.NullNameException;
import com.tp.contenedores.domain.models.EstadoSolicitud;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class QueryEstadoSolicitud {

    private final IEstadoSolicitudRepository estadoSolicitudRepository;

    public List<EstadoSolicitud> getAll(){return this.estadoSolicitudRepository.findAll();}

    public EstadoSolicitud findById(Integer id){
        if (id == null){
            throw new NullIdException("id es null");
        }
        return this.estadoSolicitudRepository.findById(id).orElse(null);
    }

    public EstadoSolicitud findByName(String name){
        if (name == null){
            throw new NullNameException("nombre es null");
        }
        return this.estadoSolicitudRepository.findByNombre(name).orElse(null);
    }

}
