package com.vid.java.springboot.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handlerResourceNotFoundException(ResourceNotFoundException ex){
        ErrorResponse response=new ErrorResponse(ex.getMessage(),ex.getHttpStatus());
        return new ResponseEntity<>(response,ex.getHttpStatus());
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ErrorResponse> handlerBadRequestException(BadRequestException ex){
        ErrorResponse response=new ErrorResponse(ex.getMessage(),ex.getHttpStatus());
        return  new ResponseEntity<>(response,ex.getHttpStatus());
    }

    @ExceptionHandler(MissingParameterException.class)
    public ResponseEntity<ErrorResponse> handleMissingParameterException(MissingParameterException ex){
        ErrorResponse response=new ErrorResponse(ex.getMessage(),ex.getHttpStatus());
        return  new ResponseEntity<>(response,ex.getHttpStatus());
    }
}
