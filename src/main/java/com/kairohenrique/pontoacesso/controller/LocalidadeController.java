package com.kairohenrique.pontoacesso.controller;

import com.kairohenrique.pontoacesso.dto.AcessoLocalidadeResponse;
import com.kairohenrique.pontoacesso.dto.LocalidadeRequest;
import com.kairohenrique.pontoacesso.dto.LocalidadeResponse;
import com.kairohenrique.pontoacesso.service.LocalidadeService;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@Tag(name = "Localidades")
@RestController
@RequestMapping("/api/v1/localidades")
@RequiredArgsConstructor
public class LocalidadeController {

    private final LocalidadeService localidadeService;

    @Operation(summary = "Cadastrar localidade")
    @PostMapping
    public ResponseEntity<LocalidadeResponse> criar(@Valid @RequestBody LocalidadeRequest request) {
        LocalidadeResponse response = localidadeService.criar(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    @Operation(summary = "Listar localidades")
    @GetMapping
    public List<LocalidadeResponse> listar() {
        return localidadeService.listar();
    }

    @Operation(summary = "Buscar localidade por id")
    @GetMapping("/{id}")
    public LocalidadeResponse buscarPorId(@PathVariable Long id) {
        return localidadeService.buscarPorId(id);
    }

    @Operation(summary = "Verificar se o usuario possui o nivel de acesso exigido pela localidade")
    @GetMapping("/{id}/acesso")
    public AcessoLocalidadeResponse verificarAcesso(
            @PathVariable Long id,
            @RequestParam Long usuarioId
    ) {
        return localidadeService.verificarAcesso(id, usuarioId);
    }

    @Operation(summary = "Atualizar localidade")
    @PutMapping("/{id}")
    public LocalidadeResponse atualizar(
            @PathVariable Long id,
            @Valid @RequestBody LocalidadeRequest request
    ) {
        return localidadeService.atualizar(id, request);
    }

    @Operation(summary = "Excluir localidade")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        localidadeService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
