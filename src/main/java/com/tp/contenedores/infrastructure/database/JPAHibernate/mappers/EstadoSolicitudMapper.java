package com.tp.contenedores.infrastructure.database.JPAHibernate.mappers;

import com.tp.contenedores.domain.models.EstadoSolicitud;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;


@Converter(autoApply = false)
public class EstadoSolicitudMapper implements AttributeConverter<EstadoSolicitud, Integer> {

    @Override public Integer convertToDatabaseColumn(EstadoSolicitud attribute) {
        return attribute == null ? null : attribute.getId();
    }
    @Override public EstadoSolicitud convertToEntityAttribute(Integer dbData) {
        return EstadoSolicitud.fromId(dbData);
    }
}
