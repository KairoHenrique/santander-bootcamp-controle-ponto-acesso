package com.kairohenrique.pontoacesso.repository;

import com.kairohenrique.pontoacesso.entity.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpresaRepository extends JpaRepository<Empresa, Long> {
}
