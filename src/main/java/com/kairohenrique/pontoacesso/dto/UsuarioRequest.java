package com.kairohenrique.pontoacesso.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record UsuarioRequest(
        @NotBlank @Size(max = 150) String nome,
        @NotNull Long categoriaId,
        @NotNull Long empresaId,
        @NotNull Long nivelAcessoId,
        @NotNull Long jornadaTrabalhoId,
        @NotNull @DecimalMin(value = "0.00", inclusive = true) BigDecimal tolerancia,
        @NotNull LocalDateTime inicioJornada,
        @NotNull LocalDateTime finalJornada
) {
}
