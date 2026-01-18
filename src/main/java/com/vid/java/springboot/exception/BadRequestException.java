package com.vid.java.springboot.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;


@Data
@AllArgsConstructor
public class BadRequestException extends RuntimeException{


    private String message;
    private HttpStatus httpStatus;


    public BadRequestException(String message) {
        this.message = message;
        this.httpStatus=HttpStatus.BAD_REQUEST;
    }

}
