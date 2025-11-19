package com.tp.contenedores.application.useCases;

import com.tp.contenedores.domain.exceptions.NullIdException;
import com.tp.contenedores.domain.models.EstadoSolicitud;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
@AllArgsConstructor
public class QueryEstadoSolicitud {

    public List<EstadoSolicitud> getAll(){
        return Arrays.asList(EstadoSolicitud.values());
    }

    public EstadoSolicitud findById(Integer id){
        if (id == null){
            throw new NullIdException("id es null");
        }
        return EstadoSolicitud.fromId(id);
    }
}
