package org.example.practicaservidorud1.controller;

import org.example.practicaservidorud1.exception.ValidarDatosException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ManejadorExcepciones {

    @ExceptionHandler(ValidarDatosException.class)
    public String validarDatos() {
        return "errorValidacion";
    }
}

