package com.kairohenrique.pontoacesso.service;

import com.kairohenrique.pontoacesso.dto.CategoriaUsuarioRequest;
import com.kairohenrique.pontoacesso.dto.CategoriaUsuarioResponse;
import com.kairohenrique.pontoacesso.entity.CategoriaUsuario;
import com.kairohenrique.pontoacesso.exception.ResourceNotFoundException;
import com.kairohenrique.pontoacesso.repository.CategoriaUsuarioRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class CategoriaUsuarioService {

    private static final String RECURSO = "CategoriaUsuario";

    private final CategoriaUsuarioRepository categoriaUsuarioRepository;

    @Transactional
    public CategoriaUsuarioResponse criar(CategoriaUsuarioRequest request) {
        CategoriaUsuario entity = CategoriaUsuario.builder()
                .descricao(request.descricao())
                .build();
        CategoriaUsuario salva = categoriaUsuarioRepository.save(entity);
        log.info("Categoria criada id={}", salva.getId());
        return toResponse(salva);
    }

    @Transactional(readOnly = true)
    public List<CategoriaUsuarioResponse> listar() {
        return categoriaUsuarioRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public CategoriaUsuarioResponse buscarPorId(Long id) {
        return toResponse(obter(id));
    }

    @Transactional
    public CategoriaUsuarioResponse atualizar(Long id, CategoriaUsuarioRequest request) {
        CategoriaUsuario entity = obter(id);
        entity.setDescricao(request.descricao());
        log.info("Categoria atualizada id={}", id);
        return toResponse(entity);
    }

    @Transactional
    public void excluir(Long id) {
        CategoriaUsuario entity = obter(id);
        categoriaUsuarioRepository.delete(entity);
        log.info("Categoria excluida id={}", id);
    }

    public CategoriaUsuario obter(Long id) {
        return categoriaUsuarioRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of(RECURSO, id));
    }

    private CategoriaUsuarioResponse toResponse(CategoriaUsuario entity) {
        return new CategoriaUsuarioResponse(entity.getId(), entity.getDescricao());
    }
}
