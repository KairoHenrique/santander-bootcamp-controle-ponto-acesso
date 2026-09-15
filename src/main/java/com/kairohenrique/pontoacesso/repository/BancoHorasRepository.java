package com.kairohenrique.pontoacesso.repository;

import com.kairohenrique.pontoacesso.entity.BancoHoras;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BancoHorasRepository extends JpaRepository<BancoHoras, Long> {

    @EntityGraph(attributePaths = {"usuario", "movimentacao"})
    @Override
    List<BancoHoras> findAll();

    @EntityGraph(attributePaths = {"usuario", "movimentacao"})
    @Override
    Optional<BancoHoras> findById(Long id);

    @Query("""
            select distinct b from BancoHoras b
            join fetch b.usuario
            left join fetch b.movimentacao
            where b.usuario.id = :usuarioId
            order by b.dataTrabalhada desc
            """)
    List<BancoHoras> findByUsuarioIdWithAssociations(@Param("usuarioId") Long usuarioId);
}
