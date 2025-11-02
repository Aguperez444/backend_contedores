package com.tp.contenedores.application.ports;
import com.tp.contenedores.domain.models.Usuario;
import java.util.Optional;
import java.util.List;

public interface IUsuarioRepository {
    Optional<Usuario> findById(Long id);
    Optional<Usuario> findByNombre(String nombre);
    Usuario createNew(Usuario usuario);
    List<Usuario> findAll();
}
