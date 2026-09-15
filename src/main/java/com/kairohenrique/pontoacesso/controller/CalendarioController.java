package com.kairohenrique.pontoacesso.controller;

import com.kairohenrique.pontoacesso.dto.CalendarioRequest;
import com.kairohenrique.pontoacesso.dto.CalendarioResponse;
import com.kairohenrique.pontoacesso.service.CalendarioService;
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

@Tag(name = "Calendarios")
@RestController
@RequestMapping("/api/v1/calendarios")
@RequiredArgsConstructor
public class CalendarioController {

    private final CalendarioService calendarioService;

    @Operation(summary = "Cadastrar calendario")
    @PostMapping
    public ResponseEntity<CalendarioResponse> criar(@Valid @RequestBody CalendarioRequest request) {
        CalendarioResponse response = calendarioService.criar(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    @Operation(summary = "Listar calendarios")
    @GetMapping
    public List<CalendarioResponse> listar() {
        return calendarioService.listar();
    }

    @Operation(summary = "Buscar calendario por id")
    @GetMapping("/{id}")
    public CalendarioResponse buscarPorId(@PathVariable Long id) {
        return calendarioService.buscarPorId(id);
    }

    @Operation(summary = "Atualizar calendario")
    @PutMapping("/{id}")
    public CalendarioResponse atualizar(
            @PathVariable Long id,
            @Valid @RequestBody CalendarioRequest request
    ) {
        return calendarioService.atualizar(id, request);
    }

    @Operation(summary = "Excluir calendario")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        calendarioService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
