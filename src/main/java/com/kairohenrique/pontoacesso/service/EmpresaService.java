package com.kairohenrique.pontoacesso.service;

import com.kairohenrique.pontoacesso.dto.EmpresaRequest;
import com.kairohenrique.pontoacesso.dto.EmpresaResponse;
import com.kairohenrique.pontoacesso.entity.Empresa;
import com.kairohenrique.pontoacesso.exception.ResourceNotFoundException;
import com.kairohenrique.pontoacesso.repository.EmpresaRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmpresaService {

    private static final String RECURSO = "Empresa";

    private final EmpresaRepository empresaRepository;

    @Transactional
    public EmpresaResponse criar(EmpresaRequest request) {
        Empresa entity = toEntity(request);
        Empresa salva = empresaRepository.save(entity);
        log.info("Empresa criada id={}", salva.getId());
        return toResponse(salva);
    }

    @Transactional(readOnly = true)
    public List<EmpresaResponse> listar() {
        return empresaRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public EmpresaResponse buscarPorId(Long id) {
        return toResponse(obter(id));
    }

    @Transactional
    public EmpresaResponse atualizar(Long id, EmpresaRequest request) {
        Empresa entity = obter(id);
        aplicar(entity, request);
        log.info("Empresa atualizada id={}", id);
        return toResponse(entity);
    }

    @Transactional
    public void excluir(Long id) {
        Empresa entity = obter(id);
        empresaRepository.delete(entity);
        log.info("Empresa excluida id={}", id);
    }

    public Empresa obter(Long id) {
        return empresaRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of(RECURSO, id));
    }

    private Empresa toEntity(EmpresaRequest request) {
        Empresa entity = new Empresa();
        aplicar(entity, request);
        return entity;
    }

    private void aplicar(Empresa entity, EmpresaRequest request) {
        entity.setDescricao(request.descricao());
        entity.setCnpj(request.cnpj());
        entity.setEndereco(request.endereco());
        entity.setBairro(request.bairro());
        entity.setCidade(request.cidade());
        entity.setEstado(request.estado().toUpperCase());
        entity.setTelefone(request.telefone());
    }

    private EmpresaResponse toResponse(Empresa entity) {
        return new EmpresaResponse(
                entity.getId(),
                entity.getDescricao(),
                entity.getCnpj(),
                entity.getEndereco(),
                entity.getBairro(),
                entity.getCidade(),
                entity.getEstado(),
                entity.getTelefone()
        );
    }
}
