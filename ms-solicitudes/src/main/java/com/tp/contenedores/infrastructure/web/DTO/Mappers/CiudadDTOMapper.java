package com.tp.contenedores.infrastructure.web.DTO.Mappers;

import com.tp.contenedores.domain.models.Ciudad;
import com.tp.contenedores.domain.models.Provincia;
import com.tp.contenedores.infrastructure.web.DTO.request.Ruta.CiudadDTO;

public class CiudadDTOMapper {
    public static Ciudad toDomain(CiudadDTO dto) {
        Provincia provincia = Provincia.fromId(dto.getProvinciaId());
        return new Ciudad(
                dto.getCiudadId(),
                dto.getNombre(),
                dto.getCodigoPostal(),
                provincia
        );
    }
}

