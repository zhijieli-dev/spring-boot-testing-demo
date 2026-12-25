package com.example.exception.sport;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum SportExceptionEnum {
    SPORT_NOT_FOUND(1000, "Sport not found", HttpStatus.NOT_FOUND),
    SPORT_ALREADY_EXISTS(1001, "Sport already exists", HttpStatus.CONFLICT);

    private final Integer code;
    private final String message;
    private final HttpStatus status;
}
