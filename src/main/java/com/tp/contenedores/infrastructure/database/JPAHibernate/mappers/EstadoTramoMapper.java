package com.tp.contenedores.infrastructure.database.JPAHibernate.mappers;

import com.tp.contenedores.domain.models.EstadoTramo;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = false)
public class EstadoTramoMapper implements AttributeConverter<EstadoTramo, Integer> {
    @Override public Integer convertToDatabaseColumn(EstadoTramo attribute) {
        return attribute == null ? null : attribute.getId();
    }
    @Override public EstadoTramo convertToEntityAttribute(Integer dbData) {
        return EstadoTramo.fromId(dbData);
    }
}
