package com.kairohenrique.pontoacesso.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record UsuarioResponse(
        Long id,
        String nome,
        IdDescricaoResponse categoria,
        IdDescricaoResponse empresa,
        IdDescricaoResponse nivelAcesso,
        IdDescricaoResponse jornadaTrabalho,
        BigDecimal tolerancia,
        LocalDateTime inicioJornada,
        LocalDateTime finalJornada
) {
}
