package org.example.practicaservidorud1.exception;

public class ValidarDatosException extends RuntimeException {
    public ValidarDatosException(String mensaje) {
        super(mensaje);
    }
}
