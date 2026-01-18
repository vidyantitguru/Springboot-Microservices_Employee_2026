package com.vid.java.springboot.exception;

import org.springframework.http.HttpStatus;

public class MissingParameterException extends RuntimeException{

    private String message;
    private HttpStatus httpStatus;

    public MissingParameterException(String message) {
        this.message = message;
        this.httpStatus = httpStatus.BAD_REQUEST;
    }


    @Override
    public String getMessage() {
        return message;
    }
    public HttpStatus getHttpStatus() {
        return httpStatus;
    }
}
