package com.kairohenrique.pontoacesso.repository;

import com.kairohenrique.pontoacesso.entity.Movimentacao;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface MovimentacaoRepository extends JpaRepository<Movimentacao, Long> {

    boolean existsByUsuarioIdAndDataSaidaIsNull(Long usuarioId);

    @Query("""
            select distinct m from Movimentacao m
            join fetch m.usuario
            left join fetch m.ocorrencia
            left join fetch m.calendario
            where m.usuario.id = :usuarioId
            order by m.dataEntrada desc
            """)
    List<Movimentacao> findByUsuarioIdWithAssociations(@Param("usuarioId") Long usuarioId);
}
