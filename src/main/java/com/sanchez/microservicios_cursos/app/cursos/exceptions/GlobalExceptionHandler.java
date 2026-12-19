package com.sanchez.microservicios_cursos.app.cursos.exceptions;


import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;


public class GlobalExceptionHandler {
    @ExceptionHandler(NotFoundException.class)
    public ProblemDetail handleNotFound(NotFoundException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
    }

//    @ExceptionHandler(HandlerMethodValidationException.class)
//    public ProblemDetail handleValidation(HandlerMethodValidationException ex) {
//        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Invalid request data");
//    }
}
