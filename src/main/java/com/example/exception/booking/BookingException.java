package com.example.exception.booking;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class BookingException extends RuntimeException {
    private final Integer code;
    private final HttpStatus status;

    public BookingException(BookingExceptionEnum exceptionEnum) {
        super(exceptionEnum.getMessage());
        this.code = exceptionEnum.getCode();
        this.status = exceptionEnum.getStatus();
    }
}
