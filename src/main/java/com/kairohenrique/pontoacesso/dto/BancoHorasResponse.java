package com.kairohenrique.pontoacesso.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record BancoHorasResponse(
        Long id,
        Long usuarioId,
        Long movimentacaoId,
        LocalDateTime dataTrabalhada,
        BigDecimal quantidadeHoras,
        BigDecimal saldoHoras
) {
}
