package com.kairohenrique.pontoacesso.repository;

import com.kairohenrique.pontoacesso.entity.Calendario;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CalendarioRepository extends JpaRepository<Calendario, Long> {

    @EntityGraph(attributePaths = "tipoData")
    @Override
    List<Calendario> findAll();

    @EntityGraph(attributePaths = "tipoData")
    @Override
    Optional<Calendario> findById(Long id);
}
