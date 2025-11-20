package com.tp.contenedores.infrastructure.web.DTO.Mappers;

import com.tp.contenedores.domain.models.GeoLocalizacion;
import com.tp.contenedores.infrastructure.web.DTO.request.Ruta.GeoLocalizacionDTO;

public class GeoLocalizacionDTOMapper {
    public static GeoLocalizacion toDomain(GeoLocalizacionDTO dto) {
        return new GeoLocalizacion(null, dto.getLatitud(), dto.getLongitud());
    }
}

