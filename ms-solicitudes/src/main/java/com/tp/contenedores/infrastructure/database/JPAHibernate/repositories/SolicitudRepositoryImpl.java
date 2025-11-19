package com.tp.contenedores.infrastructure.database.JPAHibernate.repositories;


import com.tp.contenedores.application.ports.ISolicitudRepository;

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
        SolicitudORM orm = SolicitudMapper.toORM(Solicitud);
        em.merge(orm);
        em.flush();
        return SolicitudMapper.toDomain(orm);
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
