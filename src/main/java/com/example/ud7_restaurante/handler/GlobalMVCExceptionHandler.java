package com.example.ud7_restaurante.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.ud7_restaurante.exception.ConflictoException;
import com.example.ud7_restaurante.exception.RecursoNoEncontradoException;

@ControllerAdvice
public class GlobalMVCExceptionHandler {

    @ExceptionHandler(RecursoNoEncontradoException.class)
    public ResponseEntity<String> recursoNoencontrado(Model model, RecursoNoEncontradoException ex){
        return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(ex.getMessage());
    }

    @ExceptionHandler(ConflictoException.class)
    public ResponseEntity<String> conflictoException(Model model, ConflictoException ex) {

        return ResponseEntity
        .status(HttpStatus.CONFLICT)
        .body(ex.getMessage());
    }
}
