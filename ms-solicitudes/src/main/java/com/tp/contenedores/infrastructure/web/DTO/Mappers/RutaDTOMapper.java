package com.tp.contenedores.infrastructure.web.DTO.Mappers;

import com.tp.contenedores.domain.models.Ruta;
import com.tp.contenedores.infrastructure.web.DTO.request.Ruta.RutaDTO;

import java.util.stream.Collectors;

public class RutaDTOMapper {

    public static Ruta toDomain(RutaDTO dto) {
        return new Ruta(
                null,  // rutaId: viene nueva, así que lo dejás null
                dto.getCantidadTramos(),
                dto.getCantidadDepositos(),
                GeoLocalizacionDTOMapper.toDomain(dto.getLocalizacionOrigen()),
                dto.getCalleOrigen(),
                dto.getAlturaOrigen(),
                CiudadDTOMapper.toDomain(dto.getCiudadOrigen()),
                GeoLocalizacionDTOMapper.toDomain(dto.getLocalizacionDestino()),
                dto.getCalleDestino(),
                dto.getAlturaDestino(),
                CiudadDTOMapper.toDomain(dto.getCiudadDestino()),
                dto.getTramos().stream()
                        .map(TramoDTOMapper::toDomain)
                        .collect(Collectors.toList()),
                dto.getDistancia(),
                dto.getTiempoEstimado(),
                null,
                dto.getCostoEstimado(),
                null
        );
    }
}

