package com.kairohenrique.pontoacesso.service;

import com.kairohenrique.pontoacesso.dto.BancoHorasRequest;
import com.kairohenrique.pontoacesso.dto.BancoHorasResponse;
import com.kairohenrique.pontoacesso.entity.BancoHoras;
import com.kairohenrique.pontoacesso.entity.Movimentacao;
import com.kairohenrique.pontoacesso.entity.Usuario;
import com.kairohenrique.pontoacesso.exception.BusinessRuleException;
import com.kairohenrique.pontoacesso.exception.ResourceNotFoundException;
import com.kairohenrique.pontoacesso.repository.BancoHorasRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class BancoHorasService {

    private static final String RECURSO = "BancoHoras";

    private final BancoHorasRepository bancoHorasRepository;
    private final UsuarioService usuarioService;
    private final MovimentacaoService movimentacaoService;

    @Transactional
    public BancoHorasResponse criar(BancoHorasRequest request) {
        BancoHoras entity = new BancoHoras();
        aplicar(entity, request);
        BancoHoras salvo = bancoHorasRepository.save(entity);
        log.info("Banco de horas criado id={} usuarioId={}", salvo.getId(), request.usuarioId());
        return toResponse(salvo);
    }

    @Transactional(readOnly = true)
    public List<BancoHorasResponse> listar() {
        return bancoHorasRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public BancoHorasResponse buscarPorId(Long id) {
        return toResponse(obter(id));
    }

    @Transactional(readOnly = true)
    public List<BancoHorasResponse> listarPorUsuario(Long usuarioId) {
        usuarioService.obter(usuarioId);
        return bancoHorasRepository.findByUsuarioIdWithAssociations(usuarioId).stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public BancoHorasResponse atualizar(Long id, BancoHorasRequest request) {
        BancoHoras entity = obter(id);
        aplicar(entity, request);
        log.info("Banco de horas atualizado id={}", id);
        return toResponse(entity);
    }

    @Transactional
    public void excluir(Long id) {
        BancoHoras entity = obter(id);
        bancoHorasRepository.delete(entity);
        log.info("Banco de horas excluido id={}", id);
    }

    private BancoHoras obter(Long id) {
        return bancoHorasRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of(RECURSO, id));
    }

    private void aplicar(BancoHoras entity, BancoHorasRequest request) {
        Usuario usuario = usuarioService.obter(request.usuarioId());
        entity.setUsuario(usuario);
        entity.setMovimentacao(resolverMovimentacao(request, usuario));
        entity.setDataTrabalhada(request.dataTrabalhada());
        entity.setQuantidadeHoras(request.quantidadeHoras());
        entity.setSaldoHoras(request.saldoHoras());
    }

    private Movimentacao resolverMovimentacao(BancoHorasRequest request, Usuario usuario) {
        if (request.movimentacaoId() == null) {
            return null;
        }
        Movimentacao movimentacao = movimentacaoService.obter(request.movimentacaoId());
        if (!movimentacao.getUsuario().getId().equals(usuario.getId())) {
            throw new BusinessRuleException(
                    "Movimentacao id=" + request.movimentacaoId()
                            + " nao pertence ao usuario id=" + usuario.getId()
            );
        }
        return movimentacao;
    }

    private BancoHorasResponse toResponse(BancoHoras entity) {
        return new BancoHorasResponse(
                entity.getId(),
                entity.getUsuario().getId(),
                entity.getMovimentacao() == null ? null : entity.getMovimentacao().getId(),
                entity.getDataTrabalhada(),
                entity.getQuantidadeHoras(),
                entity.getSaldoHoras()
        );
    }
}
