package com.kairohenrique.pontoacesso.controller;

import com.kairohenrique.pontoacesso.dto.BancoHorasRequest;
import com.kairohenrique.pontoacesso.dto.BancoHorasResponse;
import com.kairohenrique.pontoacesso.service.BancoHorasService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@Tag(name = "Banco de Horas")
@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class BancoHorasController {

    private final BancoHorasService bancoHorasService;

    @Operation(summary = "Cadastrar lancamento de banco de horas")
    @PostMapping("/banco-horas")
    public ResponseEntity<BancoHorasResponse> criar(@Valid @RequestBody BancoHorasRequest request) {
        BancoHorasResponse response = bancoHorasService.criar(request);
        URI location = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/api/v1/banco-horas/{id}")
                .buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    @Operation(summary = "Listar lancamentos de banco de horas")
    @GetMapping("/banco-horas")
    public List<BancoHorasResponse> listar() {
        return bancoHorasService.listar();
    }

    @Operation(summary = "Buscar lancamento de banco de horas por id")
    @GetMapping("/banco-horas/{id}")
    public BancoHorasResponse buscarPorId(@PathVariable Long id) {
        return bancoHorasService.buscarPorId(id);
    }

    @Operation(summary = "Listar banco de horas de um usuario")
    @GetMapping("/usuarios/{usuarioId}/banco-horas")
    public List<BancoHorasResponse> listarPorUsuario(@PathVariable Long usuarioId) {
        return bancoHorasService.listarPorUsuario(usuarioId);
    }

    @Operation(summary = "Atualizar lancamento de banco de horas")
    @PutMapping("/banco-horas/{id}")
    public BancoHorasResponse atualizar(
            @PathVariable Long id,
            @Valid @RequestBody BancoHorasRequest request
    ) {
        return bancoHorasService.atualizar(id, request);
    }

    @Operation(summary = "Excluir lancamento de banco de horas")
    @DeleteMapping("/banco-horas/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        bancoHorasService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
