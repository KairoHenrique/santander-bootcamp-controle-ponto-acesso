package com.kairohenrique.pontoacesso.dto;

public record AcessoLocalidadeResponse(
        Long localidadeId,
        String localidadeDescricao,
        Long usuarioId,
        Long nivelAcessoUsuarioId,
        Long nivelAcessoExigidoId,
        boolean permitido
) {
}
