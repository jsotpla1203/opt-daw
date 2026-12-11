package com.simulacro4.simulacro4.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class BicicletaNoDisponibleException extends ResponseStatusException {
    public BicicletaNoDisponibleException(String mensaje) {
        super(HttpStatus.CONFLICT, mensaje);
    }
}