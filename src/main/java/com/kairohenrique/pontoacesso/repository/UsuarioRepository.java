package com.kairohenrique.pontoacesso.repository;

import com.kairohenrique.pontoacesso.entity.Usuario;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    @EntityGraph(attributePaths = {"categoriaUsuario", "empresa", "nivelAcesso", "jornadaTrabalho"})
    @Override
    List<Usuario> findAll();

    @EntityGraph(attributePaths = {"categoriaUsuario", "empresa", "nivelAcesso", "jornadaTrabalho"})
    @Override
    Optional<Usuario> findById(Long id);
}
