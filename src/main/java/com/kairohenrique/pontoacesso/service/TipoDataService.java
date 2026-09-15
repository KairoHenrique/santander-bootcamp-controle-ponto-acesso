package com.kairohenrique.pontoacesso.service;

import com.kairohenrique.pontoacesso.dto.TipoDataRequest;
import com.kairohenrique.pontoacesso.dto.TipoDataResponse;
import com.kairohenrique.pontoacesso.entity.TipoData;
import com.kairohenrique.pontoacesso.exception.ResourceNotFoundException;
import com.kairohenrique.pontoacesso.repository.TipoDataRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class TipoDataService {

    private static final String RECURSO = "TipoData";

    private final TipoDataRepository tipoDataRepository;

    @Transactional
    public TipoDataResponse criar(TipoDataRequest request) {
        TipoData entity = TipoData.builder()
                .descricao(request.descricao())
                .build();
        TipoData salvo = tipoDataRepository.save(entity);
        log.info("TipoData criado id={}", salvo.getId());
        return toResponse(salvo);
    }

    @Transactional(readOnly = true)
    public List<TipoDataResponse> listar() {
        return tipoDataRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public TipoDataResponse buscarPorId(Long id) {
        return toResponse(obter(id));
    }

    @Transactional
    public TipoDataResponse atualizar(Long id, TipoDataRequest request) {
        TipoData entity = obter(id);
        entity.setDescricao(request.descricao());
        log.info("TipoData atualizado id={}", id);
        return toResponse(entity);
    }

    @Transactional
    public void excluir(Long id) {
        TipoData entity = obter(id);
        tipoDataRepository.delete(entity);
        log.info("TipoData excluido id={}", id);
    }

    public TipoData obter(Long id) {
        return tipoDataRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of(RECURSO, id));
    }

    private TipoDataResponse toResponse(TipoData entity) {
        return new TipoDataResponse(entity.getId(), entity.getDescricao());
    }
}
