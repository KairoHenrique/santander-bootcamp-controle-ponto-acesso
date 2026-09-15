package com.kairohenrique.pontoacesso.service;

import com.kairohenrique.pontoacesso.dto.OcorrenciaRequest;
import com.kairohenrique.pontoacesso.dto.OcorrenciaResponse;
import com.kairohenrique.pontoacesso.entity.Ocorrencia;
import com.kairohenrique.pontoacesso.exception.ResourceNotFoundException;
import com.kairohenrique.pontoacesso.repository.OcorrenciaRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class OcorrenciaService {

    private static final String RECURSO = "Ocorrencia";

    private final OcorrenciaRepository ocorrenciaRepository;

    @Transactional
    public OcorrenciaResponse criar(OcorrenciaRequest request) {
        Ocorrencia entity = Ocorrencia.builder()
                .nome(request.nome())
                .descricao(request.descricao())
                .build();
        Ocorrencia salva = ocorrenciaRepository.save(entity);
        log.info("Ocorrencia criada id={}", salva.getId());
        return toResponse(salva);
    }

    @Transactional(readOnly = true)
    public List<OcorrenciaResponse> listar() {
        return ocorrenciaRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public OcorrenciaResponse buscarPorId(Long id) {
        return toResponse(obter(id));
    }

    @Transactional
    public OcorrenciaResponse atualizar(Long id, OcorrenciaRequest request) {
        Ocorrencia entity = obter(id);
        entity.setNome(request.nome());
        entity.setDescricao(request.descricao());
        log.info("Ocorrencia atualizada id={}", id);
        return toResponse(entity);
    }

    @Transactional
    public void excluir(Long id) {
        Ocorrencia entity = obter(id);
        ocorrenciaRepository.delete(entity);
        log.info("Ocorrencia excluida id={}", id);
    }

    private Ocorrencia obter(Long id) {
        return ocorrenciaRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of(RECURSO, id));
    }

    private OcorrenciaResponse toResponse(Ocorrencia entity) {
        return new OcorrenciaResponse(entity.getId(), entity.getNome(), entity.getDescricao());
    }
}
