package com.tp.contenedores.infrastructure.database.JPAHibernate.mappers;
import com.tp.contenedores.domain.models.Rol;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = false)
public class RolMapper implements AttributeConverter<Rol, Integer> {
    @Override public Integer convertToDatabaseColumn(Rol attribute) {
        return attribute == null ? null : attribute.getId();
    }
    @Override public Rol convertToEntityAttribute(Integer dbData) {
        return Rol.fromId(dbData);
    }
}


