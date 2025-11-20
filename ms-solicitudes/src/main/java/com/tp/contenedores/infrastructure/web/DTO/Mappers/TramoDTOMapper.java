package com.tp.contenedores.infrastructure.web.DTO.Mappers;

import com.tp.contenedores.domain.models.EstadoTramo;
import com.tp.contenedores.domain.models.TipoTramo;
import com.tp.contenedores.domain.models.Tramo;
import com.tp.contenedores.infrastructure.web.DTO.request.Ruta.TramoDTO;

public class TramoDTOMapper {

    public static Tramo toDomain(TramoDTO dto) {
        return new Tramo(
                null,  // tramoId
                dto.getOrden(),
                TipoTramo.valueOf(dto.getTipoTramo()),
                EstadoTramo.valueOf(dto.getEstadoTramo()),
                GeoLocalizacionDTOMapper.toDomain(dto.getOrigen()),
                GeoLocalizacionDTOMapper.toDomain(dto.getDestino()),
                dto.getCostoEstimado(),
                dto.getCostoReal(),
                dto.getTarifaId(),
                dto.getFechaHoraInicioEstimada(),
                dto.getFechaHoraFinEstimada(),
                null,
                null,
                null,
                DepositoDtoMapper.toDomain(dto.getDepositoOrigen()),
                DepositoDtoMapper.toDomain(dto.getDepositoDestino())
        );
    }
}

