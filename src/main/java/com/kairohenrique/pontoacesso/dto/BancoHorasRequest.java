package com.kairohenrique.pontoacesso.dto;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record BancoHorasRequest(
        @NotNull Long usuarioId,
        Long movimentacaoId,
        @NotNull LocalDateTime dataTrabalhada,
        @NotNull BigDecimal quantidadeHoras,
        @NotNull BigDecimal saldoHoras
) {
}
