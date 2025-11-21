package com.tp.contenedores.infrastructure.web.DTO.response;

import com.tp.contenedores.domain.models.Contenedor;
import com.tp.contenedores.domain.models.EstadoContenedor;
import com.tp.contenedores.domain.models.GeoLocalizacion;
import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class ContenedorEstadoUbicacionResponse {
    private EstadoContenedor estado;
    private GeoLocalizacion Ubicacion;
    private Contenedor contenedor;
}
