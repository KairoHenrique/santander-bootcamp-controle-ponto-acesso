package com.kairohenrique.pontoacesso.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record JornadaTrabalhoRequest(
        @NotBlank @Size(max = 100) String descricao
) {
}
