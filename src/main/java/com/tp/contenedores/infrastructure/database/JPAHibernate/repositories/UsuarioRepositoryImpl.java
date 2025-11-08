package com.tp.contenedores.infrastructure.database.JPAHibernate.repositories;

import com.tp.contenedores.domain.models.Usuario;
import com.tp.contenedores.application.ports.IUsuarioRepository;
import com.tp.contenedores.infrastructure.database.JPAHibernate.models.UsuarioORM;
import com.tp.contenedores.infrastructure.database.JPAHibernate.mappers.UsuarioMapper;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository // Eliminé component porque repository ya es un estereotipo de component
@Transactional
public class UsuarioRepositoryImpl implements IUsuarioRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    public Optional<Usuario> findById(Long id) {
        UsuarioORM orm = em.find(UsuarioORM.class, id);
        return Optional.ofNullable(orm).map(UsuarioMapper::toDomain);
    }

    @Override
    public List<Usuario> findByNombre(String nombre) {
        var query = em.createQuery("""
                SELECT u FROM UsuarioORM u
                WHERE LOWER(u.nombreUsuario) LIKE LOWER(CONCAT('%', :nombre, '%'))
                """, UsuarioORM.class);
        query.setParameter("nombre", nombre);

        List<UsuarioORM> result = query.getResultList();

        return result.stream()
                .map(UsuarioMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Usuario> findAll() {
        var result = em.createQuery("SELECT u FROM UsuarioORM u", UsuarioORM.class)
                .getResultList();
        return result.stream()
                .map(UsuarioMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Usuario createNew(Usuario usuario) {
        var orm = UsuarioMapper.toORM(usuario); // id null → persist genera el id
        em.persist(orm);
        // flush() opcional si querés asegurarte de obtener el id ya asignado
        em.flush();
        return UsuarioMapper.toDomain(orm);
    }
}

