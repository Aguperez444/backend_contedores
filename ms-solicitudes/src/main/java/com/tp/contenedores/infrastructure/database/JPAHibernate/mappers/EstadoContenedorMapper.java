package com.tp.contenedores.infrastructure.database.JPAHibernate.mappers;

import com.tp.contenedores.domain.models.EstadoContenedor;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class EstadoContenedorMapper implements AttributeConverter<EstadoContenedor, Integer> {
    @Override public Integer convertToDatabaseColumn(EstadoContenedor attribute) {
        return attribute == null ? null : attribute.getId();
    }
    @Override public EstadoContenedor convertToEntityAttribute(Integer dbData) {
        return EstadoContenedor.fromId(dbData);
    }
}
