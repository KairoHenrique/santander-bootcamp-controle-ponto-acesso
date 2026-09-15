package com.kairohenrique.pontoacesso.dto;

public record EmpresaResponse(
        Long id,
        String descricao,
        String cnpj,
        String endereco,
        String bairro,
        String cidade,
        String estado,
        String telefone
) {
}
