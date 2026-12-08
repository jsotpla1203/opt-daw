package com.simulacro2.simulacro2.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class LimiteCapturasException extends ResponseStatusException {
    public LimiteCapturasException(String message) {
        super(HttpStatus.BAD_REQUEST, message);
    }
}
