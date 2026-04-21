package com.github.maxhernandezg.exception;

import org.springframework.http.HttpStatus;

public class NotFoundException extends BusinessException {
    public NotFoundException(String resource, Object id) {
        super("NOT_FOUND",
                String.format("%s con id '%s' no encontrado", resource, id),
                HttpStatus.NOT_FOUND);
    }
}
