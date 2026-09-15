package com.kairohenrique.pontoacesso.controller;

import com.kairohenrique.pontoacesso.dto.MovimentacaoResponse;
import com.kairohenrique.pontoacesso.service.MovimentacaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Movimentacoes")
@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class MovimentacaoController {

    private final MovimentacaoService movimentacaoService;

    @Operation(summary = "Registrar entrada (clock-in) do usuario")
    @PostMapping("/usuarios/{usuarioId}/entrada")
    @ResponseStatus(HttpStatus.CREATED)
    public MovimentacaoResponse registrarEntrada(@PathVariable Long usuarioId) {
        return movimentacaoService.registrarEntrada(usuarioId);
    }

    @Operation(summary = "Registrar saida (clock-out) da movimentacao")
    @PutMapping("/movimentacoes/{id}/saida")
    public MovimentacaoResponse registrarSaida(@PathVariable Long id) {
        return movimentacaoService.registrarSaida(id);
    }

    @Operation(summary = "Listar movimentacoes de um usuario")
    @GetMapping("/usuarios/{usuarioId}/movimentacoes")
    public List<MovimentacaoResponse> listarPorUsuario(@PathVariable Long usuarioId) {
        return movimentacaoService.listarPorUsuario(usuarioId);
    }
}
