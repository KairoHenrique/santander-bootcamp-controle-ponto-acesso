package com.kairohenrique.pontoacesso.service;

import com.kairohenrique.pontoacesso.dto.IdDescricaoResponse;
import com.kairohenrique.pontoacesso.dto.UsuarioRequest;
import com.kairohenrique.pontoacesso.dto.UsuarioResponse;
import com.kairohenrique.pontoacesso.entity.Usuario;
import com.kairohenrique.pontoacesso.exception.ResourceNotFoundException;
import com.kairohenrique.pontoacesso.repository.UsuarioRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class UsuarioService {

    private static final String RECURSO = "Usuario";

    private final UsuarioRepository usuarioRepository;
    private final CategoriaUsuarioService categoriaUsuarioService;
    private final EmpresaService empresaService;
    private final NivelAcessoService nivelAcessoService;
    private final JornadaTrabalhoService jornadaTrabalhoService;

    @Transactional
    public UsuarioResponse criar(UsuarioRequest request) {
        Usuario entity = new Usuario();
        aplicar(entity, request);
        Usuario salvo = usuarioRepository.save(entity);
        log.info("Usuario criado id={}", salvo.getId());
        return toResponse(salvo);
    }

    @Transactional(readOnly = true)
    public List<UsuarioResponse> listar() {
        return usuarioRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public UsuarioResponse buscarPorId(Long id) {
        return toResponse(obter(id));
    }

    @Transactional
    public UsuarioResponse atualizar(Long id, UsuarioRequest request) {
        Usuario entity = obter(id);
        aplicar(entity, request);
        log.info("Usuario atualizado id={}", id);
        return toResponse(entity);
    }

    @Transactional
    public void excluir(Long id) {
        Usuario entity = obter(id);
        usuarioRepository.delete(entity);
        log.info("Usuario excluido id={}", id);
    }

    public Usuario obter(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of(RECURSO, id));
    }

    private void aplicar(Usuario entity, UsuarioRequest request) {
        entity.setNome(request.nome());
        entity.setCategoriaUsuario(categoriaUsuarioService.obter(request.categoriaId()));
        entity.setEmpresa(empresaService.obter(request.empresaId()));
        entity.setNivelAcesso(nivelAcessoService.obter(request.nivelAcessoId()));
        entity.setJornadaTrabalho(jornadaTrabalhoService.obter(request.jornadaTrabalhoId()));
        entity.setTolerancia(request.tolerancia());
        entity.setInicioJornada(request.inicioJornada());
        entity.setFinalJornada(request.finalJornada());
    }

    private UsuarioResponse toResponse(Usuario entity) {
        return new UsuarioResponse(
                entity.getId(),
                entity.getNome(),
                new IdDescricaoResponse(entity.getCategoriaUsuario().getId(), entity.getCategoriaUsuario().getDescricao()),
                new IdDescricaoResponse(entity.getEmpresa().getId(), entity.getEmpresa().getDescricao()),
                new IdDescricaoResponse(entity.getNivelAcesso().getId(), entity.getNivelAcesso().getDescricao()),
                new IdDescricaoResponse(entity.getJornadaTrabalho().getId(), entity.getJornadaTrabalho().getDescricao()),
                entity.getTolerancia(),
                entity.getInicioJornada(),
                entity.getFinalJornada()
        );
    }
}
