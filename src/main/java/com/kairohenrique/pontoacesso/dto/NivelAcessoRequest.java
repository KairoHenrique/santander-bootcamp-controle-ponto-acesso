package com.kairohenrique.pontoacesso.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record NivelAcessoRequest(
        @NotBlank @Size(max = 100) String descricao
) {
}
