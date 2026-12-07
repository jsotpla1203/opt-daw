package com.simulacro1.simulacro1.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class CitaOcupadaException extends ResponseStatusException {
    public CitaOcupadaException(String message) {
        super(HttpStatus.CONFLICT, message);
    }
}
