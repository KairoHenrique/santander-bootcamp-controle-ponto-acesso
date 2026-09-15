package com.kairohenrique.pontoacesso.repository;

import com.kairohenrique.pontoacesso.entity.Localidade;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LocalidadeRepository extends JpaRepository<Localidade, Long> {

    @EntityGraph(attributePaths = "nivelAcesso")
    @Override
    List<Localidade> findAll();

    @EntityGraph(attributePaths = "nivelAcesso")
    @Override
    Optional<Localidade> findById(Long id);
}
