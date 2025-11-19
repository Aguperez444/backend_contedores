package com.tp.contenedores.infrastructure.database.JPAHibernate.repositories;

import com.tp.contenedores.application.ports.IDepositoRepository;
import com.tp.contenedores.domain.models.Deposito;
import com.tp.contenedores.infrastructure.database.JPAHibernate.mappers.DepositoMapper;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.DepositoORM;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@Transactional
public class DepositoRepositoryImpl implements IDepositoRepository {
    @PersistenceContext
    private EntityManager em;

    @Override
    public Optional<Deposito> findById(Integer id) {
        DepositoORM orm = em.find(DepositoORM.class, id);
        return Optional.ofNullable(orm).map(DepositoMapper::toDomain);
    }

    @Override
    public Deposito createNew(Deposito deposito) {
        DepositoORM orm = DepositoMapper.toORM(deposito);
        em.persist(orm);
        em.flush();
        return DepositoMapper.toDomain(orm);
    }

    @Override
    public Deposito update(Deposito deposito) {
        DepositoORM orm = DepositoMapper.toORM(deposito);
        em.merge(orm);
        em.flush();
        return DepositoMapper.toDomain(orm);
    }

    @Override
    public void delete(Deposito deposito) {
        DepositoORM orm = DepositoMapper.toORM(deposito);
        em.remove(orm);
        em.flush();
    }

    @Override
    public List<Deposito> findAll() {
        var result = em.createQuery("SELECT d FROM DepositoORM d", DepositoORM.class)
                .getResultList();
        return result.stream()
                .map(DepositoMapper::toDomain)
                .collect(Collectors.toList());
    }
}
