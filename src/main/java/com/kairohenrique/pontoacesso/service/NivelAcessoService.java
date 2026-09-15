package com.kairohenrique.pontoacesso.service;

import com.kairohenrique.pontoacesso.dto.NivelAcessoRequest;
import com.kairohenrique.pontoacesso.dto.NivelAcessoResponse;
import com.kairohenrique.pontoacesso.entity.NivelAcesso;
import com.kairohenrique.pontoacesso.exception.ResourceNotFoundException;
import com.kairohenrique.pontoacesso.repository.NivelAcessoRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class NivelAcessoService {

    private static final String RECURSO = "NivelAcesso";

    private final NivelAcessoRepository nivelAcessoRepository;

    @Transactional
    public NivelAcessoResponse criar(NivelAcessoRequest request) {
        NivelAcesso entity = NivelAcesso.builder()
                .descricao(request.descricao())
                .build();
        NivelAcesso salva = nivelAcessoRepository.save(entity);
        log.info("Nivel de acesso criado id={}", salva.getId());
        return toResponse(salva);
    }

    @Transactional(readOnly = true)
    public List<NivelAcessoResponse> listar() {
        return nivelAcessoRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public NivelAcessoResponse buscarPorId(Long id) {
        return toResponse(obter(id));
    }

    @Transactional
    public NivelAcessoResponse atualizar(Long id, NivelAcessoRequest request) {
        NivelAcesso entity = obter(id);
        entity.setDescricao(request.descricao());
        log.info("Nivel de acesso atualizado id={}", id);
        return toResponse(entity);
    }

    @Transactional
    public void excluir(Long id) {
        NivelAcesso entity = obter(id);
        nivelAcessoRepository.delete(entity);
        log.info("Nivel de acesso excluido id={}", id);
    }

    public NivelAcesso obter(Long id) {
        return nivelAcessoRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of(RECURSO, id));
    }

    private NivelAcessoResponse toResponse(NivelAcesso entity) {
        return new NivelAcessoResponse(entity.getId(), entity.getDescricao());
    }
}
