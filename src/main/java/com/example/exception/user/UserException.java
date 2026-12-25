package com.example.exception.user;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class UserException extends RuntimeException {
    private final Integer code;
    private final HttpStatus status;

    public UserException(UserExceptionEnum exceptionEnum) {
        super(exceptionEnum.getMessage());
        this.code = exceptionEnum.getCode();
        this.status = exceptionEnum.getStatus();
    }
}
