package com.kairohenrique.pontoacesso.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record OcorrenciaRequest(
        @NotBlank @Size(max = 80) String nome,
        @NotBlank @Size(max = 255) String descricao
) {
}
