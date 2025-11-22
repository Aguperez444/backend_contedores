package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.ISolicitudRepository;
import com.tp.contenedores.domain.exceptions.SolicitudNotFoundException;
import com.tp.contenedores.domain.models.Solicitud;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class QuerySolicitud {

    private final ISolicitudRepository solicitudRepository;

    public List<Solicitud> getAll(){
        return solicitudRepository.findAll();
    }

    public Solicitud findById(Integer solicitudId){
        return solicitudRepository.findById(solicitudId).orElseThrow(() -> new SolicitudNotFoundException(solicitudId));
    }

}
