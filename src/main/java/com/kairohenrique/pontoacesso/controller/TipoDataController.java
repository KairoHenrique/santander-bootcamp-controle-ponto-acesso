package com.kairohenrique.pontoacesso.controller;

import com.kairohenrique.pontoacesso.dto.TipoDataRequest;
import com.kairohenrique.pontoacesso.dto.TipoDataResponse;
import com.kairohenrique.pontoacesso.service.TipoDataService;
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

@Tag(name = "Tipos de Data")
@RestController
@RequestMapping("/api/v1/tipos-data")
@RequiredArgsConstructor
public class TipoDataController {

    private final TipoDataService tipoDataService;

    @Operation(summary = "Cadastrar tipo de data")
    @PostMapping
    public ResponseEntity<TipoDataResponse> criar(@Valid @RequestBody TipoDataRequest request) {
        TipoDataResponse response = tipoDataService.criar(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    @Operation(summary = "Listar tipos de data")
    @GetMapping
    public List<TipoDataResponse> listar() {
        return tipoDataService.listar();
    }

    @Operation(summary = "Buscar tipo de data por id")
    @GetMapping("/{id}")
    public TipoDataResponse buscarPorId(@PathVariable Long id) {
        return tipoDataService.buscarPorId(id);
    }

    @Operation(summary = "Atualizar tipo de data")
    @PutMapping("/{id}")
    public TipoDataResponse atualizar(
            @PathVariable Long id,
            @Valid @RequestBody TipoDataRequest request
    ) {
        return tipoDataService.atualizar(id, request);
    }

    @Operation(summary = "Excluir tipo de data")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        tipoDataService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
