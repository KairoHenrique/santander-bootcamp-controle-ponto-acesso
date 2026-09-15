package com.kairohenrique.pontoacesso.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.kairohenrique.pontoacesso.dto.JornadaTrabalhoRequest;
import com.kairohenrique.pontoacesso.dto.JornadaTrabalhoResponse;
import com.kairohenrique.pontoacesso.exception.GlobalExceptionHandler;
import com.kairohenrique.pontoacesso.exception.ResourceNotFoundException;
import com.kairohenrique.pontoacesso.service.JornadaTrabalhoService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(JornadaTrabalhoController.class)
@Import(GlobalExceptionHandler.class)
class JornadaTrabalhoControllerTest {

    private static final String BASE_URL = "/api/v1/jornadas";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private JornadaTrabalhoService jornadaTrabalhoService;

    @Test
    void deveCriarJornada() throws Exception {
        JornadaTrabalhoRequest request = new JornadaTrabalhoRequest("Comercial 08:00-17:00");
        when(jornadaTrabalhoService.criar(any(JornadaTrabalhoRequest.class)))
                .thenReturn(new JornadaTrabalhoResponse(1L, request.descricao()));

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", org.hamcrest.Matchers.containsString(BASE_URL + "/1")))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.descricao").value("Comercial 08:00-17:00"));
    }

    @Test
    void deveListarJornadas() throws Exception {
        when(jornadaTrabalhoService.listar()).thenReturn(
                List.of(new JornadaTrabalhoResponse(1L, "Comercial 08:00-17:00"))
        );

        mockMvc.perform(get(BASE_URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].descricao").value("Comercial 08:00-17:00"));
    }

    @Test
    void deveBuscarJornadaPorId() throws Exception {
        when(jornadaTrabalhoService.buscarPorId(1L))
                .thenReturn(new JornadaTrabalhoResponse(1L, "Turno 12x36"));

        mockMvc.perform(get(BASE_URL + "/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.descricao").value("Turno 12x36"));
    }

    @Test
    void deveRetornar404QuandoJornadaNaoExiste() throws Exception {
        when(jornadaTrabalhoService.buscarPorId(99L))
                .thenThrow(ResourceNotFoundException.of("JornadaTrabalho", 99L));

        mockMvc.perform(get(BASE_URL + "/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.path").value(BASE_URL + "/99"))
                .andExpect(jsonPath("$.message").value("JornadaTrabalho nao encontrado para o id=99"));
    }

    @Test
    void deveAtualizarJornada() throws Exception {
        JornadaTrabalhoRequest request = new JornadaTrabalhoRequest("Noturno");
        when(jornadaTrabalhoService.atualizar(eq(1L), any(JornadaTrabalhoRequest.class)))
                .thenReturn(new JornadaTrabalhoResponse(1L, "Noturno"));

        mockMvc.perform(put(BASE_URL + "/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.descricao").value("Noturno"));
    }

    @Test
    void deveExcluirJornada() throws Exception {
        doNothing().when(jornadaTrabalhoService).excluir(1L);

        mockMvc.perform(delete(BASE_URL + "/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void deveRetornar400QuandoDescricaoVazia() throws Exception {
        JornadaTrabalhoRequest request = new JornadaTrabalhoRequest("  ");

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.fieldErrors.descricao").exists());
    }

    @Test
    void deveRetornar404AoExcluirJornadaInexistente() throws Exception {
        doThrow(ResourceNotFoundException.of("JornadaTrabalho", 7L))
                .when(jornadaTrabalhoService).excluir(7L);

        mockMvc.perform(delete(BASE_URL + "/7"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }
}
