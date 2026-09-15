package com.kairohenrique.pontoacesso.controller;

import com.kairohenrique.pontoacesso.dto.CategoriaUsuarioRequest;
import com.kairohenrique.pontoacesso.dto.CategoriaUsuarioResponse;
import com.kairohenrique.pontoacesso.service.CategoriaUsuarioService;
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

@Tag(name = "Categorias de Usuario")
@RestController
@RequestMapping("/api/v1/categorias")
@RequiredArgsConstructor
public class CategoriaUsuarioController {

    private final CategoriaUsuarioService categoriaUsuarioService;

    @Operation(summary = "Cadastrar categoria de usuario")
    @PostMapping
    public ResponseEntity<CategoriaUsuarioResponse> criar(@Valid @RequestBody CategoriaUsuarioRequest request) {
        CategoriaUsuarioResponse response = categoriaUsuarioService.criar(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    @Operation(summary = "Listar categorias de usuario")
    @GetMapping
    public List<CategoriaUsuarioResponse> listar() {
        return categoriaUsuarioService.listar();
    }

    @Operation(summary = "Buscar categoria de usuario por id")
    @GetMapping("/{id}")
    public CategoriaUsuarioResponse buscarPorId(@PathVariable Long id) {
        return categoriaUsuarioService.buscarPorId(id);
    }

    @Operation(summary = "Atualizar categoria de usuario")
    @PutMapping("/{id}")
    public CategoriaUsuarioResponse atualizar(
            @PathVariable Long id,
            @Valid @RequestBody CategoriaUsuarioRequest request
    ) {
        return categoriaUsuarioService.atualizar(id, request);
    }

    @Operation(summary = "Excluir categoria de usuario")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        categoriaUsuarioService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
