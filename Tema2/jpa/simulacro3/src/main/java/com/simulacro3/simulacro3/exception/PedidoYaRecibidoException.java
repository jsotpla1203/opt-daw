package com.simulacro3.simulacro3.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class PedidoYaRecibidoException extends ResponseStatusException {
    public PedidoYaRecibidoException(String message) {
        super(HttpStatus.CONFLICT, message);
    }
}
