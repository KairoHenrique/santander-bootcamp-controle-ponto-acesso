package com.kairohenrique.pontoacesso.service;

import com.kairohenrique.pontoacesso.dto.MovimentacaoResponse;
import com.kairohenrique.pontoacesso.entity.Movimentacao;
import com.kairohenrique.pontoacesso.entity.Usuario;
import com.kairohenrique.pontoacesso.exception.BusinessRuleException;
import com.kairohenrique.pontoacesso.exception.ResourceNotFoundException;
import com.kairohenrique.pontoacesso.repository.MovimentacaoRepository;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Clock;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class MovimentacaoService {

    private static final String RECURSO = "Movimentacao";
    private static final BigDecimal SEGUNDOS_POR_HORA = BigDecimal.valueOf(3600);

    private final MovimentacaoRepository movimentacaoRepository;
    private final UsuarioService usuarioService;
    private final Clock clock;

    @Transactional
    public MovimentacaoResponse registrarEntrada(Long usuarioId) {
        Usuario usuario = usuarioService.obter(usuarioId);
        if (movimentacaoRepository.existsByUsuarioIdAndDataSaidaIsNull(usuarioId)) {
            throw new BusinessRuleException(
                    "Ja existe uma entrada em aberto para o usuario id=" + usuarioId
            );
        }
        Movimentacao movimentacao = Movimentacao.builder()
                .usuario(usuario)
                .dataEntrada(LocalDateTime.now(clock))
                .build();
        Movimentacao salva = movimentacaoRepository.save(movimentacao);
        log.info("Entrada registrada movimentacaoId={} usuarioId={}", salva.getId(), usuarioId);
        return toResponse(salva);
    }

    @Transactional
    public MovimentacaoResponse registrarSaida(Long movimentacaoId) {
        Movimentacao movimentacao = movimentacaoRepository.findById(movimentacaoId)
                .orElseThrow(() -> ResourceNotFoundException.of(RECURSO, movimentacaoId));
        if (movimentacao.getDataSaida() != null) {
            throw new BusinessRuleException("Movimentacao ja possui saida: id=" + movimentacaoId);
        }
        LocalDateTime dataSaida = LocalDateTime.now(clock);
        if (dataSaida.isBefore(movimentacao.getDataEntrada())) {
            throw new BusinessRuleException(
                    "Data de saida anterior a entrada na movimentacao id=" + movimentacaoId
            );
        }
        movimentacao.setDataSaida(dataSaida);
        movimentacao.setPeriodo(calcularPeriodoEmHoras(movimentacao.getDataEntrada(), dataSaida));
        log.info(
                "Saida registrada movimentacaoId={} usuarioId={}",
                movimentacaoId,
                movimentacao.getUsuario().getId()
        );
        return toResponse(movimentacao);
    }

    @Transactional(readOnly = true)
    public List<MovimentacaoResponse> listarPorUsuario(Long usuarioId) {
        usuarioService.obter(usuarioId);
        return movimentacaoRepository.findByUsuarioIdWithAssociations(usuarioId).stream()
                .map(this::toResponse)
                .toList();
    }

    public Movimentacao obter(Long id) {
        return movimentacaoRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of(RECURSO, id));
    }

    BigDecimal calcularPeriodoEmHoras(LocalDateTime entrada, LocalDateTime saida) {
        long segundos = Duration.between(entrada, saida).toSeconds();
        return BigDecimal.valueOf(segundos)
                .divide(SEGUNDOS_POR_HORA, 2, RoundingMode.HALF_UP);
    }

    private MovimentacaoResponse toResponse(Movimentacao entity) {
        return new MovimentacaoResponse(
                entity.getId(),
                entity.getUsuario().getId(),
                entity.getDataEntrada(),
                entity.getDataSaida(),
                entity.getPeriodo(),
                entity.getOcorrencia() == null ? null : entity.getOcorrencia().getId(),
                entity.getCalendario() == null ? null : entity.getCalendario().getId()
        );
    }
}
