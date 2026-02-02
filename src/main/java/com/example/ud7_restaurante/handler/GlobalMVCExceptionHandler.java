package com.example.ud7_restaurante.handler;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.ud7_restaurante.exception.RecursoNoEncontradoException;

@ControllerAdvice
public class GlobalMVCExceptionHandler {

    @ExceptionHandler(RecursoNoEncontradoException.class)
    public String recursoNoencontrado(Model model, RecursoNoEncontradoException ex){
        model.addAttribute("mensaje", ex.getMessage());
        return "404";
    }

    
}
