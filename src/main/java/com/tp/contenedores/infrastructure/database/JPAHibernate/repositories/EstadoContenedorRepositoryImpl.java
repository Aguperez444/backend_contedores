package com.tp.contenedores.infrastructure.database.JPAHibernate.repositories;

import com.tp.contenedores.application.ports.IEstadoContenedorRepository;
import com.tp.contenedores.domain.models.EstadoContenedor;
import com.tp.contenedores.infrastructure.database.JPAHibernate.mappers.EstadoContenedorMapper;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.EstadoContenedorORM;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@Transactional
public class EstadoContenedorRepositoryImpl implements IEstadoContenedorRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    public Optional<EstadoContenedor> findById(Integer id) {
        EstadoContenedorORM orm = em.find(EstadoContenedorORM.class, id);
        return Optional.ofNullable(orm).map(EstadoContenedorMapper::toDomain);
    }

    @Override
    public List<EstadoContenedor> findByNombre(String nombre) {
        var query = em.createQuery("""
            SELECT ec FROM EstadoContenedorORM ec 
            WHERE LOWER(ec.nombre) LIKE LOWER(CONCAT('%', :nombre, '%'))
            """, EstadoContenedorORM.class);
        query.setParameter("nombre", nombre);

        List<EstadoContenedorORM> result = query.getResultList();

        return result.stream()
                .map(EstadoContenedorMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public EstadoContenedor createNew(EstadoContenedor estadoContenedor) {
        EstadoContenedorORM orm = EstadoContenedorMapper.toORM(estadoContenedor);
        em.persist(orm);
        em.flush();
        return EstadoContenedorMapper.toDomain(orm);
    }

    @Override
    public EstadoContenedor update(EstadoContenedor estadoContenedor) {
        EstadoContenedorORM orm = EstadoContenedorMapper.toORM(estadoContenedor);
        em.merge(orm);
        em.flush();
        return EstadoContenedorMapper.toDomain(orm);
    }

    @Override
    public void delete(EstadoContenedor estadoContenedor) {
        EstadoContenedorORM orm = EstadoContenedorMapper.toORM(estadoContenedor);
        em.remove(orm);
        em.flush();
    }

    @Override
    public List<EstadoContenedor> findAll() {
        var result = em.createQuery("SELECT ec FROM EstadoContenedorORM ec", EstadoContenedorORM.class)
                .getResultList();
        return result.stream()
                .map(EstadoContenedorMapper::toDomain)
                .collect(Collectors.toList());
    }
}
