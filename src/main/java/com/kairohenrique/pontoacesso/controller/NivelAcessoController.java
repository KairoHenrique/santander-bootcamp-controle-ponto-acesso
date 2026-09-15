package com.kairohenrique.pontoacesso.controller;

import com.kairohenrique.pontoacesso.dto.NivelAcessoRequest;
import com.kairohenrique.pontoacesso.dto.NivelAcessoResponse;
import com.kairohenrique.pontoacesso.service.NivelAcessoService;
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

@Tag(name = "Niveis de Acesso")
@RestController
@RequestMapping("/api/v1/niveis-acesso")
@RequiredArgsConstructor
public class NivelAcessoController {

    private final NivelAcessoService nivelAcessoService;

    @Operation(summary = "Cadastrar nivel de acesso")
    @PostMapping
    public ResponseEntity<NivelAcessoResponse> criar(@Valid @RequestBody NivelAcessoRequest request) {
        NivelAcessoResponse response = nivelAcessoService.criar(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    @Operation(summary = "Listar niveis de acesso")
    @GetMapping
    public List<NivelAcessoResponse> listar() {
        return nivelAcessoService.listar();
    }

    @Operation(summary = "Buscar nivel de acesso por id")
    @GetMapping("/{id}")
    public NivelAcessoResponse buscarPorId(@PathVariable Long id) {
        return nivelAcessoService.buscarPorId(id);
    }

    @Operation(summary = "Atualizar nivel de acesso")
    @PutMapping("/{id}")
    public NivelAcessoResponse atualizar(
            @PathVariable Long id,
            @Valid @RequestBody NivelAcessoRequest request
    ) {
        return nivelAcessoService.atualizar(id, request);
    }

    @Operation(summary = "Excluir nivel de acesso")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        nivelAcessoService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
