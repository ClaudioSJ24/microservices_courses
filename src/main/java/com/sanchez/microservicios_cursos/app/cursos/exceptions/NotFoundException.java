package com.sanchez.microservicios_cursos.app.cursos.exceptions;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) { super(message); }
}
