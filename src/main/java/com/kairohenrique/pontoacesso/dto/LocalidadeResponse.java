package com.kairohenrique.pontoacesso.dto;

public record LocalidadeResponse(
        Long id,
        String descricao,
        IdDescricaoResponse nivelAcesso
) {
}
