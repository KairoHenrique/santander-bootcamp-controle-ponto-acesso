package com.kairohenrique.pontoacesso.service;

import com.kairohenrique.pontoacesso.dto.JornadaTrabalhoRequest;
import com.kairohenrique.pontoacesso.dto.JornadaTrabalhoResponse;
import com.kairohenrique.pontoacesso.entity.JornadaTrabalho;
import com.kairohenrique.pontoacesso.exception.ResourceNotFoundException;
import com.kairohenrique.pontoacesso.repository.JornadaTrabalhoRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class JornadaTrabalhoService {

    private static final String RECURSO = "JornadaTrabalho";

    private final JornadaTrabalhoRepository jornadaTrabalhoRepository;

    @Transactional
    public JornadaTrabalhoResponse criar(JornadaTrabalhoRequest request) {
        JornadaTrabalho entity = JornadaTrabalho.builder()
                .descricao(request.descricao())
                .build();
        JornadaTrabalho salva = jornadaTrabalhoRepository.save(entity);
        log.info("Jornada criada id={}", salva.getId());
        return toResponse(salva);
    }

    @Transactional(readOnly = true)
    public List<JornadaTrabalhoResponse> listar() {
        return jornadaTrabalhoRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public JornadaTrabalhoResponse buscarPorId(Long id) {
        return toResponse(obter(id));
    }

    @Transactional
    public JornadaTrabalhoResponse atualizar(Long id, JornadaTrabalhoRequest request) {
        JornadaTrabalho entity = obter(id);
        entity.setDescricao(request.descricao());
        log.info("Jornada atualizada id={}", id);
        return toResponse(entity);
    }

    @Transactional
    public void excluir(Long id) {
        JornadaTrabalho entity = obter(id);
        jornadaTrabalhoRepository.delete(entity);
        log.info("Jornada excluida id={}", id);
    }

    public JornadaTrabalho obter(Long id) {
        return jornadaTrabalhoRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of(RECURSO, id));
    }

    private JornadaTrabalhoResponse toResponse(JornadaTrabalho entity) {
        return new JornadaTrabalhoResponse(entity.getId(), entity.getDescricao());
    }
}
