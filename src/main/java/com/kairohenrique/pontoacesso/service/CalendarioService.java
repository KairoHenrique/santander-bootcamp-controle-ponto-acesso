package com.kairohenrique.pontoacesso.service;

import com.kairohenrique.pontoacesso.dto.CalendarioRequest;
import com.kairohenrique.pontoacesso.dto.CalendarioResponse;
import com.kairohenrique.pontoacesso.dto.IdDescricaoResponse;
import com.kairohenrique.pontoacesso.entity.Calendario;
import com.kairohenrique.pontoacesso.entity.TipoData;
import com.kairohenrique.pontoacesso.exception.ResourceNotFoundException;
import com.kairohenrique.pontoacesso.repository.CalendarioRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class CalendarioService {

    private static final String RECURSO = "Calendario";

    private final CalendarioRepository calendarioRepository;
    private final TipoDataService tipoDataService;

    @Transactional
    public CalendarioResponse criar(CalendarioRequest request) {
        Calendario entity = Calendario.builder()
                .tipoData(tipoDataService.obter(request.tipoDataId()))
                .descricao(request.descricao())
                .dataEspecial(request.dataEspecial())
                .build();
        Calendario salvo = calendarioRepository.save(entity);
        log.info("Calendario criado id={}", salvo.getId());
        return toResponse(salvo);
    }

    @Transactional(readOnly = true)
    public List<CalendarioResponse> listar() {
        return calendarioRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public CalendarioResponse buscarPorId(Long id) {
        return toResponse(obter(id));
    }

    @Transactional
    public CalendarioResponse atualizar(Long id, CalendarioRequest request) {
        Calendario entity = obter(id);
        entity.setTipoData(tipoDataService.obter(request.tipoDataId()));
        entity.setDescricao(request.descricao());
        entity.setDataEspecial(request.dataEspecial());
        log.info("Calendario atualizado id={}", id);
        return toResponse(entity);
    }

    @Transactional
    public void excluir(Long id) {
        Calendario entity = obter(id);
        calendarioRepository.delete(entity);
        log.info("Calendario excluido id={}", id);
    }

    private Calendario obter(Long id) {
        return calendarioRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of(RECURSO, id));
    }

    private CalendarioResponse toResponse(Calendario entity) {
        TipoData tipoData = entity.getTipoData();
        return new CalendarioResponse(
                entity.getId(),
                new IdDescricaoResponse(tipoData.getId(), tipoData.getDescricao()),
                entity.getDescricao(),
                entity.getDataEspecial()
        );
    }
}
