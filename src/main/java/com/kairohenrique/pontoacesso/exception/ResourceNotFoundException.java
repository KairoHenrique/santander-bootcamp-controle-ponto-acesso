package com.kairohenrique.pontoacesso.exception;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public static ResourceNotFoundException of(String recurso, Long id) {
        return new ResourceNotFoundException(recurso + " nao encontrado para o id=" + id);
    }
}
