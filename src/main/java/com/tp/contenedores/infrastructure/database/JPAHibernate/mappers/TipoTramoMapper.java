package com.tp.contenedores.infrastructure.database.JPAHibernate.mappers;


import com.tp.contenedores.domain.models.TipoTramo;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = false)
public class TipoTramoMapper implements AttributeConverter<TipoTramo, Integer> {
    @Override public Integer convertToDatabaseColumn(TipoTramo attribute) {
        return attribute == null ? null : attribute.getId();
    }
    @Override public TipoTramo convertToEntityAttribute(Integer dbData) {
        return TipoTramo.fromId(dbData);
    }
}