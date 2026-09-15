package com.kairohenrique.pontoacesso.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record LocalidadeRequest(
        @NotBlank @Size(max = 100) String descricao,
        @NotNull Long nivelAcessoId
) {
}
