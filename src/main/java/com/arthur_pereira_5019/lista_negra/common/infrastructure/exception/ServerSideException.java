package com.arthur_pereira_5019.lista_negra.common.infrastructure.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
public class ServerSideException extends RuntimeException {
    public ServerSideException(String message) {
        super(message);
    }
}
