package com.tp.contenedores.infrastructure.database.JPAHibernate.repositories;

import com.tp.contenedores.application.ports.ITipoCamionRepository;
import com.tp.contenedores.domain.models.TipoCamion;

import com.tp.contenedores.infrastructure.database.JPAHibernate.mappers.TipoCamionMapper;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.TipoCamionORM;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@Transactional
public class TipoCamionRepositoryImpl implements ITipoCamionRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    public TipoCamion createNew(TipoCamion camion) {
        TipoCamionORM orm = TipoCamionMapper.toORM(camion);
        em.persist(orm);
        em.flush();
        return TipoCamionMapper.toDomain(orm);
    }

    @Override
    public Optional<TipoCamion> findById(Integer id) {
        TipoCamionORM orm = em.find(TipoCamionORM.class, id);
        return Optional.ofNullable(orm).map(TipoCamionMapper::toDomain);
    }


    @Override
    public List<TipoCamion> findAll() {
        var result = em.createQuery("SELECT tc FROM TipoCamionORM tc", TipoCamionORM.class)
                .getResultList();
        return result.stream()
                .map(TipoCamionMapper::toDomain)
                .collect(Collectors.toList());
    }
}
