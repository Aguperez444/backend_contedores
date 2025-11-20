package com.tp.contenedores.infrastructure.database.JPAHibernate.repositories;


import com.tp.contenedores.application.ports.ISolicitudRepository;

import com.tp.contenedores.domain.exceptions.SolicitudNotFoundException;
import com.tp.contenedores.domain.models.Solicitud;
import com.tp.contenedores.infrastructure.database.JPAHibernate.mappers.SolicitudMapper;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.SolicitudORM;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@Transactional
public class SolicitudRepositoryImpl implements ISolicitudRepository {
    @PersistenceContext
    private EntityManager em;

    @Override
    public Optional<Solicitud> findById(Integer id) {
        SolicitudORM orm = em.find(SolicitudORM.class, id);
        return Optional.ofNullable(orm).map(SolicitudMapper::toDomain);
    }

    @Override
    public Solicitud createNew(Solicitud Solicitud) {
        SolicitudORM orm = SolicitudMapper.toORM(Solicitud);
        em.persist(orm);
        em.flush();
        return SolicitudMapper.toDomain(orm);
    }

    @Override
    public Solicitud update(Solicitud Solicitud) {
        // Buscar la solicitud existente en la base de datos
        SolicitudORM existingOrm = em.find(SolicitudORM.class, Solicitud.getSolicitudId());
        if (existingOrm == null) {
            throw new SolicitudNotFoundException(Solicitud.getSolicitudId());
        }
        // Convertir el domain a ORM
        SolicitudORM newOrm = SolicitudMapper.toORM(Solicitud);

        // Actualizar los campos de la solicitud existente
        existingOrm.setRuta(newOrm.getRuta());
        existingOrm.setCostoEstimado(newOrm.getCostoEstimado());
        existingOrm.setCostoReal(newOrm.getCostoReal());
        existingOrm.setTiempoEstimado(newOrm.getTiempoEstimado());
        existingOrm.setTiempoReal(newOrm.getTiempoReal());

        // Merge de la entidad existente (con cascade, persistirá la ruta y tramos)
        SolicitudORM merged = em.merge(existingOrm);
        em.flush();
        return SolicitudMapper.toDomain(merged);
    }

    @Override
    public List<Solicitud> findAll() {
        var result = em.createQuery("SELECT s FROM SolicitudORM s", SolicitudORM.class)
                .getResultList();
        return result.stream()
                .map(SolicitudMapper::toDomain)
                .collect(Collectors.toList());
    }
}
