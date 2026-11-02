package com.arthur_pereira_5019.lista_negra.presentation.controller;

import com.arthur_pereira_5019.lista_negra.infrastructure.exception.DomainException;
import com.arthur_pereira_5019.lista_negra.infrastructure.exception.DuplicatedResourceException;
import com.arthur_pereira_5019.lista_negra.infrastructure.exception.ExceptionResult;
import com.arthur_pereira_5019.lista_negra.infrastructure.exception.ServerSideException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.WebRequest;

import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

@RestController
@ControllerAdvice
public class ExceptionControllerAdvice {

    @Autowired
    private HttpServletRequest srequest;

//
//    @ExceptionHandler(AuthorizationDeniedException.class)
//    public final Object handleAuthorizationDenied(Exception ex, WebRequest request) {
//        if(srequest.getRequestURL().toString().contains("/api")) {
//            ExceptionResponse exceptionResponse = new ExceptionResponse(new Date(), ex.getMessage(), request.getDescription(false));
//            return new ResponseEntity<>(exceptionResponse, HttpStatus.UNAUTHORIZED);
//        }
//        return new RedirectView("/");
//    }

    @ExceptionHandler(RuntimeException.class)
    public final ResponseEntity<ExceptionResult> handleAllExceptions(Exception ex, WebRequest request) {
        Logger.getGlobal().log(Level.WARNING, "Untreated exception of type: " + ex.getClass() + " with message " + ex.getMessage());
        ex.printStackTrace();
        ExceptionResult exceptionResponse = new ExceptionResult(ex.getMessage(), new Date(), request.getDescription(false));
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .contentType(MediaType.APPLICATION_JSON)
                .body(exceptionResponse);
    }


    @ExceptionHandler(DomainException.class)
    public final ResponseEntity<ExceptionResult> handleDomainExceptions(Exception ex, WebRequest request) {
        return handlerDefaultResult(ex, request);
    }

    @ExceptionHandler(DuplicatedResourceException.class)
    public final ResponseEntity<ExceptionResult> handleDuplicatedResourceExceptions(Exception ex, WebRequest request) {
        return handlerDefaultResult(ex, request);
    }

    @ExceptionHandler(ServerSideException.class)
    public final ResponseEntity<ExceptionResult> handleServersideExceptions(Exception ex, WebRequest request) {
        return handlerDefaultResult(ex, request);
    }

    public final ResponseEntity<ExceptionResult> handlerDefaultResult(Exception ex, WebRequest request) {
        ExceptionResult exceptionResponse = new ExceptionResult(ex.getMessage(), new Date(), request.getDescription(false));
        return ResponseEntity.status(ex.getClass().getAnnotation(ResponseStatus.class).code())
                .contentType(MediaType.APPLICATION_JSON)
                .body(exceptionResponse);
    }


}
