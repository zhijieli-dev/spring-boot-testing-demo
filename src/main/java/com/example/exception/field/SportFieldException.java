package com.example.exception.field;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class SportFieldException extends RuntimeException {
    private final Integer code;
    private final HttpStatus status;

    public SportFieldException(SportFieldExceptionEnum exceptionEnum) {
        super(exceptionEnum.getMessage());
        this.code = exceptionEnum.getCode();
        this.status = exceptionEnum.getStatus();
    }
}
