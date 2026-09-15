package com.kairohenrique.pontoacesso.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.kairohenrique.pontoacesso.dto.MovimentacaoResponse;
import com.kairohenrique.pontoacesso.entity.Movimentacao;
import com.kairohenrique.pontoacesso.entity.Usuario;
import com.kairohenrique.pontoacesso.exception.BusinessRuleException;
import com.kairohenrique.pontoacesso.exception.ResourceNotFoundException;
import com.kairohenrique.pontoacesso.repository.MovimentacaoRepository;
import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class MovimentacaoServiceTest {

    private static final ZoneOffset ZONE = ZoneOffset.UTC;
    private static final Clock CLOCK = Clock.fixed(Instant.parse("2026-03-10T12:00:00Z"), ZONE);

    @Mock
    private MovimentacaoRepository movimentacaoRepository;

    @Mock
    private UsuarioService usuarioService;

    private MovimentacaoService movimentacaoService;

    @BeforeEach
    void setUp() {
        movimentacaoService = new MovimentacaoService(movimentacaoRepository, usuarioService, CLOCK);
    }

    @Test
    void deveRegistrarEntradaQuandoNaoHaMovimentacaoAberta() {
        Usuario usuario = usuario(1L);
        when(usuarioService.obter(1L)).thenReturn(usuario);
        when(movimentacaoRepository.existsByUsuarioIdAndDataSaidaIsNull(1L)).thenReturn(false);
        when(movimentacaoRepository.save(any(Movimentacao.class))).thenAnswer(invocation -> {
            Movimentacao movimentacao = invocation.getArgument(0);
            movimentacao.setId(10L);
            return movimentacao;
        });

        MovimentacaoResponse response = movimentacaoService.registrarEntrada(1L);

        assertThat(response.id()).isEqualTo(10L);
        assertThat(response.usuarioId()).isEqualTo(1L);
        assertThat(response.dataEntrada()).isEqualTo(LocalDateTime.of(2026, 3, 10, 12, 0));
        assertThat(response.dataSaida()).isNull();
        assertThat(response.periodo()).isNull();

        ArgumentCaptor<Movimentacao> captor = ArgumentCaptor.forClass(Movimentacao.class);
        verify(movimentacaoRepository).save(captor.capture());
        assertThat(captor.getValue().getUsuario().getId()).isEqualTo(1L);
    }

    @Test
    void naoDevePermitirDuasEntradasAbertasParaOMesmoUsuario() {
        when(usuarioService.obter(1L)).thenReturn(usuario(1L));
        when(movimentacaoRepository.existsByUsuarioIdAndDataSaidaIsNull(1L)).thenReturn(true);

        assertThatThrownBy(() -> movimentacaoService.registrarEntrada(1L))
                .isInstanceOf(BusinessRuleException.class)
                .hasMessageContaining("id=1");

        verify(movimentacaoRepository, never()).save(any());
    }

    @Test
    void deveRegistrarSaidaECalcularPeriodoEmHoras() {
        Usuario usuario = usuario(5L);
        Movimentacao movimentacao = Movimentacao.builder()
                .id(20L)
                .usuario(usuario)
                .dataEntrada(LocalDateTime.of(2026, 3, 10, 10, 0))
                .build();
        when(movimentacaoRepository.findById(20L)).thenReturn(Optional.of(movimentacao));

        MovimentacaoResponse response = movimentacaoService.registrarSaida(20L);

        assertThat(response.dataSaida()).isEqualTo(LocalDateTime.of(2026, 3, 10, 12, 0));
        assertThat(response.periodo()).isEqualByComparingTo(new BigDecimal("2.00"));
        assertThat(movimentacao.getPeriodo()).isEqualByComparingTo(new BigDecimal("2.00"));
    }

    @Test
    void deveCalcularPeriodoComMinutosFracionados() {
        Movimentacao movimentacao = Movimentacao.builder()
                .id(21L)
                .usuario(usuario(5L))
                .dataEntrada(LocalDateTime.of(2026, 3, 10, 10, 30))
                .build();
        when(movimentacaoRepository.findById(21L)).thenReturn(Optional.of(movimentacao));

        MovimentacaoResponse response = movimentacaoService.registrarSaida(21L);

        assertThat(response.periodo()).isEqualByComparingTo(new BigDecimal("1.50"));
    }

    @Test
    void naoDeveRegistrarSaidaDuasVezes() {
        Movimentacao movimentacao = Movimentacao.builder()
                .id(22L)
                .usuario(usuario(5L))
                .dataEntrada(LocalDateTime.of(2026, 3, 10, 8, 0))
                .dataSaida(LocalDateTime.of(2026, 3, 10, 11, 0))
                .periodo(new BigDecimal("3.00"))
                .build();
        when(movimentacaoRepository.findById(22L)).thenReturn(Optional.of(movimentacao));

        assertThatThrownBy(() -> movimentacaoService.registrarSaida(22L))
                .isInstanceOf(BusinessRuleException.class)
                .hasMessageContaining("id=22");
    }

    @Test
    void deveRetornar404QuandoMovimentacaoNaoExisteNaSaida() {
        when(movimentacaoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> movimentacaoService.registrarSaida(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("id=99");
    }

    private Usuario usuario(Long id) {
        return Usuario.builder().id(id).build();
    }
}
