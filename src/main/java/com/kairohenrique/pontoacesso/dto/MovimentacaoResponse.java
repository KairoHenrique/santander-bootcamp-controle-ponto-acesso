package com.kairohenrique.pontoacesso.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record MovimentacaoResponse(
        Long id,
        Long usuarioId,
        LocalDateTime dataEntrada,
        LocalDateTime dataSaida,
        BigDecimal periodo,
        Long ocorrenciaId,
        Long calendarioId
) {
}
