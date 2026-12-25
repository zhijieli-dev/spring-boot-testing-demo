package com.example.exception.sport;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class SportException extends RuntimeException {

    private final Integer code;
    private final HttpStatus httpStatus;

    public SportException(SportExceptionEnum error) {
        super(error.getMessage());
        this.code = error.getCode();
        this.httpStatus = error.getStatus();
    }
}
