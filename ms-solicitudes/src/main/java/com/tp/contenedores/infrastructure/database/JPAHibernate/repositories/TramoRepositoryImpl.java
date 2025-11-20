package com.tp.contenedores.infrastructure.database.JPAHibernate.repositories;

import com.tp.contenedores.application.ports.ITramoRepository;
import com.tp.contenedores.domain.models.Tramo;
import com.tp.contenedores.infrastructure.database.JPAHibernate.mappers.TramoMapper;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.TramoORM;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class TramoRepositoryImpl implements ITramoRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    public Optional<Tramo> findById(Integer id) {
        TramoORM orm = em.find(TramoORM.class, id);
        return Optional.ofNullable(orm).map(TramoMapper::toDomain);
    }

    @Override
    public Tramo createNew(Tramo tramo) {
        TramoORM orm = TramoMapper.toORM(tramo);
        em.persist(orm);
        em.flush();
        return TramoMapper.toDomain(orm);
    }

    @Override
    public Tramo update(Tramo tramo) {
        TramoORM orm = TramoMapper.toORM(tramo);
        em.merge(orm);
        em.flush();
        return TramoMapper.toDomain(orm);
    }

    @Override
    public void delete(Tramo tramo) {
        TramoORM orm = TramoMapper.toORM(tramo);
        em.remove(orm);
        em.flush();
    }

    @Override
    public List<Tramo> findAll() {
        var result = em.createQuery("SELECT t FROM TramoORM t", TramoORM.class)
                .getResultList();
        return result.stream()
                .map(TramoMapper::toDomain)
                .collect(Collectors.toList());
    }

}
