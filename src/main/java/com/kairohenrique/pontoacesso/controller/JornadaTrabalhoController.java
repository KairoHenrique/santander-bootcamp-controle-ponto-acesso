package com.kairohenrique.pontoacesso.controller;

import com.kairohenrique.pontoacesso.dto.JornadaTrabalhoRequest;
import com.kairohenrique.pontoacesso.dto.JornadaTrabalhoResponse;
import com.kairohenrique.pontoacesso.service.JornadaTrabalhoService;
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

@Tag(name = "Jornadas de Trabalho")
@RestController
@RequestMapping("/api/v1/jornadas")
@RequiredArgsConstructor
public class JornadaTrabalhoController {

    private final JornadaTrabalhoService jornadaTrabalhoService;

    @Operation(summary = "Cadastrar jornada de trabalho")
    @PostMapping
    public ResponseEntity<JornadaTrabalhoResponse> criar(@Valid @RequestBody JornadaTrabalhoRequest request) {
        JornadaTrabalhoResponse response = jornadaTrabalhoService.criar(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    @Operation(summary = "Listar jornadas de trabalho")
    @GetMapping
    public List<JornadaTrabalhoResponse> listar() {
        return jornadaTrabalhoService.listar();
    }

    @Operation(summary = "Buscar jornada de trabalho por id")
    @GetMapping("/{id}")
    public JornadaTrabalhoResponse buscarPorId(@PathVariable Long id) {
        return jornadaTrabalhoService.buscarPorId(id);
    }

    @Operation(summary = "Atualizar jornada de trabalho")
    @PutMapping("/{id}")
    public JornadaTrabalhoResponse atualizar(
            @PathVariable Long id,
            @Valid @RequestBody JornadaTrabalhoRequest request
    ) {
        return jornadaTrabalhoService.atualizar(id, request);
    }

    @Operation(summary = "Excluir jornada de trabalho")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        jornadaTrabalhoService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
