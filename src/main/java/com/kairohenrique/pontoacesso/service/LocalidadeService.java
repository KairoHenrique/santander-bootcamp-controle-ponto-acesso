package com.kairohenrique.pontoacesso.service;

import com.kairohenrique.pontoacesso.dto.AcessoLocalidadeResponse;
import com.kairohenrique.pontoacesso.dto.IdDescricaoResponse;
import com.kairohenrique.pontoacesso.dto.LocalidadeRequest;
import com.kairohenrique.pontoacesso.dto.LocalidadeResponse;
import com.kairohenrique.pontoacesso.entity.Localidade;
import com.kairohenrique.pontoacesso.entity.NivelAcesso;
import com.kairohenrique.pontoacesso.entity.Usuario;
import com.kairohenrique.pontoacesso.exception.ResourceNotFoundException;
import com.kairohenrique.pontoacesso.repository.LocalidadeRepository;
import java.util.List;
import java.util.Objects;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class LocalidadeService {

    private static final String RECURSO = "Localidade";

    private final LocalidadeRepository localidadeRepository;
    private final NivelAcessoService nivelAcessoService;
    private final UsuarioService usuarioService;

    @Transactional
    public LocalidadeResponse criar(LocalidadeRequest request) {
        Localidade entity = Localidade.builder()
                .descricao(request.descricao())
                .nivelAcesso(nivelAcessoService.obter(request.nivelAcessoId()))
                .build();
        Localidade salva = localidadeRepository.save(entity);
        log.info("Localidade criada id={}", salva.getId());
        return toResponse(salva);
    }

    @Transactional(readOnly = true)
    public List<LocalidadeResponse> listar() {
        return localidadeRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public LocalidadeResponse buscarPorId(Long id) {
        return toResponse(obter(id));
    }

    @Transactional
    public LocalidadeResponse atualizar(Long id, LocalidadeRequest request) {
        Localidade entity = obter(id);
        entity.setDescricao(request.descricao());
        entity.setNivelAcesso(nivelAcessoService.obter(request.nivelAcessoId()));
        log.info("Localidade atualizada id={}", id);
        return toResponse(entity);
    }

    @Transactional
    public void excluir(Long id) {
        Localidade entity = obter(id);
        localidadeRepository.delete(entity);
        log.info("Localidade excluida id={}", id);
    }

    @Transactional(readOnly = true)
    public AcessoLocalidadeResponse verificarAcesso(Long localidadeId, Long usuarioId) {
        Localidade localidade = obter(localidadeId);
        Usuario usuario = usuarioService.obter(usuarioId);
        NivelAcesso nivelExigido = localidade.getNivelAcesso();
        NivelAcesso nivelUsuario = usuario.getNivelAcesso();
        boolean permitido = Objects.equals(nivelExigido.getId(), nivelUsuario.getId());
        log.info(
                "Verificacao de acesso localidadeId={} usuarioId={} permitido={}",
                localidadeId,
                usuarioId,
                permitido
        );
        return new AcessoLocalidadeResponse(
                localidade.getId(),
                localidade.getDescricao(),
                usuario.getId(),
                nivelUsuario.getId(),
                nivelExigido.getId(),
                permitido
        );
    }

    private Localidade obter(Long id) {
        return localidadeRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of(RECURSO, id));
    }

    private LocalidadeResponse toResponse(Localidade entity) {
        NivelAcesso nivel = entity.getNivelAcesso();
        return new LocalidadeResponse(
                entity.getId(),
                entity.getDescricao(),
                new IdDescricaoResponse(nivel.getId(), nivel.getDescricao())
        );
    }
}
