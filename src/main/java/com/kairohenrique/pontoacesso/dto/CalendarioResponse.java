package com.kairohenrique.pontoacesso.dto;

import java.time.LocalDateTime;

public record CalendarioResponse(
        Long id,
        IdDescricaoResponse tipoData,
        String descricao,
        LocalDateTime dataEspecial
) {
}
