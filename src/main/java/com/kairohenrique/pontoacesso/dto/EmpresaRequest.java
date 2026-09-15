package com.kairohenrique.pontoacesso.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record EmpresaRequest(
        @NotBlank @Size(max = 150) String descricao,
        @NotBlank @Size(min = 14, max = 18) String cnpj,
        @NotBlank @Size(max = 150) String endereco,
        @NotBlank @Size(max = 80) String bairro,
        @NotBlank @Size(max = 80) String cidade,
        @NotBlank @Pattern(regexp = "[A-Za-z]{2}", message = "estado deve ser a UF com 2 letras") String estado,
        @NotBlank @Size(max = 20) String telefone
) {
}
