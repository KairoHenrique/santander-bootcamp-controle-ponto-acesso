package com.kairohenrique.pontoacesso.repository;

import com.kairohenrique.pontoacesso.entity.Ocorrencia;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OcorrenciaRepository extends JpaRepository<Ocorrencia, Long> {
}
