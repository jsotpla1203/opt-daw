package com.simulacro4.simulacro4.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class AlquilerYaDevueltoException extends ResponseStatusException {
    public AlquilerYaDevueltoException(String mensaje) {
        super(HttpStatus.CONFLICT, mensaje);
    }
}