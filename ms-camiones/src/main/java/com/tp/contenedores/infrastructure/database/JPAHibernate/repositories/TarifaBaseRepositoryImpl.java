package com.tp.contenedores.infrastructure.database.JPAHibernate.repositories;


import com.tp.contenedores.application.ports.ITarifaBaseRepository;
import com.tp.contenedores.domain.models.TarifaBase;
import com.tp.contenedores.infrastructure.database.JPAHibernate.mappers.TarifaBaseMapper;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.TarifaBaseORM;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@Transactional
public class TarifaBaseRepositoryImpl implements ITarifaBaseRepository {
    @PersistenceContext
    private EntityManager em;

    @Override
    public Optional<TarifaBase> findById(Integer id) {
        TarifaBaseORM orm = em.find(TarifaBaseORM.class, id);
        return Optional.ofNullable(orm).map(TarifaBaseMapper::toDomain);
    }

    @Override
    public TarifaBase createNew(TarifaBase tarifaBase) {
        TarifaBaseORM orm = TarifaBaseMapper.toORM(tarifaBase);
        em.persist(orm);
        em.flush();
        return TarifaBaseMapper.toDomain(orm);
    }

    @Override
    public TarifaBase update(TarifaBase tarifaBase) {
        TarifaBaseORM orm = TarifaBaseMapper.toORM(tarifaBase);
        em.merge(orm);
        em.flush();
        return TarifaBaseMapper.toDomain(orm);
    }

    @Override
    public void delete(TarifaBase deposito) {
        TarifaBaseORM orm = TarifaBaseMapper.toORM(deposito);
        em.remove(orm);
        em.flush();
    }

    @Override
    public List<TarifaBase> findAll() {
        var result = em.createQuery("SELECT tb FROM TarifaBaseORM tb", TarifaBaseORM.class)
                .getResultList();
        return result.stream()
                .map(TarifaBaseMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public TarifaBase findByParameters(Double volumenContenedorLts, Double pesoContenedorToneladas) {
        var result = em.createQuery("SELECT tb FROM TarifaBaseORM tb " +
                                "JOIN TipoCamionORM tc ON tc = tb.tipoCamion " +
                                "WHERE tc.capacidadMaxPesoToneladas >= :peso " +
                                "AND tc.capacidadMaxVolumenLts >= :volumen " +
                                "ORDER BY tc.capacidadMaxPesoToneladas ASC",
                                TarifaBaseORM.class)
                .setParameter("peso", pesoContenedorToneladas)
                .setParameter("volumen", volumenContenedorLts)
                .getResultList();

        System.out.println(result);

        return result.isEmpty() ? null : TarifaBaseMapper.toDomain(result.getFirst());
    }

}

