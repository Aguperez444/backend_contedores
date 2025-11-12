package com.tp.contenedores.infrastructure.database.JPAHibernate.mappers;
import com.tp.contenedores.domain.models.Provincia;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = false)
public class ProvinciaMapper implements AttributeConverter<Provincia, Integer> {
    @Override public Integer convertToDatabaseColumn(Provincia attribute) {
        return attribute == null ? null : attribute.getId();
    }
    @Override public Provincia convertToEntityAttribute(Integer dbData) {
        return Provincia.fromId(dbData);
    }
}


