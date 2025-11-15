package com.tp.contenedores.application.useCases;

import com.tp.contenedores.application.ports.IContenedorRepository;
import com.tp.contenedores.domain.exceptions.ContenedorNotFoundException;
import com.tp.contenedores.domain.models.CambioEstadoContenedor;
import com.tp.contenedores.domain.models.Contenedor;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ConsultarEstadoContenedor {

    private final IContenedorRepository contenedorRepository;

    @Transactional(readOnly = true)
    public String getEstado(Integer idContenedor) {
        //Busco el contenedor
        Optional<Contenedor> contenedor = contenedorRepository.findById(idContenedor);
        if (contenedor.isEmpty()) {
            throw new ContenedorNotFoundException(idContenedor);
        }
        //Busco los cambios de estado del contenedor
        List<CambioEstadoContenedor> cambiosEstado = contenedor.get().getCambioEstadoContenedor();
        //Busco el actual
        CambioEstadoContenedor cambioEstadoActual = cambiosEstado.stream()
                .filter(cambio -> cambio.getFechaFin() == null)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("El contenedor no tiene cambios de estado"));
        //Devuelvo el estado
        return cambioEstadoActual.getEstadoContenedor().toString();
    }

}
