package com.arthur_pereira_5019.lista_negra.common.infrastructure.exception;
import java.util.Date;

public record ExceptionResult(String message, Date moment, String details) {

}
