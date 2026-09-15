package com.kairohenrique.pontoacesso.controller;

import com.kairohenrique.pontoacesso.dto.OcorrenciaRequest;
import com.kairohenrique.pontoacesso.dto.OcorrenciaResponse;
import com.kairohenrique.pontoacesso.service.OcorrenciaService;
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

@Tag(name = "Ocorrencias")
@RestController
@RequestMapping("/api/v1/ocorrencias")
@RequiredArgsConstructor
public class OcorrenciaController {

    private final OcorrenciaService ocorrenciaService;

    @Operation(summary = "Cadastrar ocorrencia")
    @PostMapping
    public ResponseEntity<OcorrenciaResponse> criar(@Valid @RequestBody OcorrenciaRequest request) {
        OcorrenciaResponse response = ocorrenciaService.criar(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    @Operation(summary = "Listar ocorrencias")
    @GetMapping
    public List<OcorrenciaResponse> listar() {
        return ocorrenciaService.listar();
    }

    @Operation(summary = "Buscar ocorrencia por id")
    @GetMapping("/{id}")
    public OcorrenciaResponse buscarPorId(@PathVariable Long id) {
        return ocorrenciaService.buscarPorId(id);
    }

    @Operation(summary = "Atualizar ocorrencia")
    @PutMapping("/{id}")
    public OcorrenciaResponse atualizar(
            @PathVariable Long id,
            @Valid @RequestBody OcorrenciaRequest request
    ) {
        return ocorrenciaService.atualizar(id, request);
    }

    @Operation(summary = "Excluir ocorrencia")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        ocorrenciaService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
