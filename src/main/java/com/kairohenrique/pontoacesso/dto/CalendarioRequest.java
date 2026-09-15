package com.kairohenrique.pontoacesso.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

public record CalendarioRequest(
        @NotNull Long tipoDataId,
        @NotBlank @Size(max = 100) String descricao,
        @NotNull LocalDateTime dataEspecial
) {
}
