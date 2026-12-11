package com.simulacro3.simulacro3.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class ExcesoStockException extends ResponseStatusException {
    public ExcesoStockException(String message) {
        super(HttpStatus.UNPROCESSABLE_CONTENT, message);
    }
}
