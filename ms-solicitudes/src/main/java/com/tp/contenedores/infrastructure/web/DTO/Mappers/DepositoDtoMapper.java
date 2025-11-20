package com.tp.contenedores.infrastructure.web.DTO.Mappers;

import com.tp.contenedores.domain.models.Deposito;
import com.tp.contenedores.infrastructure.web.DTO.request.Ruta.DepositoDTO;

public class DepositoDtoMapper {

    public static Deposito toDomain(DepositoDTO dto) {
        if (dto == null) {return null;}
        return new Deposito(
                dto.getDepositoId(),
                dto.getNombre(),
                dto.getCalle(),
                dto.getAltura(),
                dto.getCiudad(),
                dto.getCostoEstadia(),
                GeoLocalizacionDTOMapper.toDomain(dto.getLocalizacion())
        );
    }

}
