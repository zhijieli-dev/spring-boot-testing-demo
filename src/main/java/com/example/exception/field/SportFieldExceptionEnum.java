package com.example.exception.field;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@RequiredArgsConstructor
@Getter
public enum SportFieldExceptionEnum {
    SPORT_FIELD_NAME_ALREADY_EXISTS(3000, "Sport field with name already exists",  HttpStatus.CONFLICT),
    SPORT_FIELD_NOT_FOUND(3001, "Sport field not found",  HttpStatus.NOT_FOUND),
    SPORT_FIELD_VALUE_NOT_CORRECT(3002, "Sport field value not correct",  HttpStatus.BAD_REQUEST);

    private final Integer code;
    private final String message;
    private final HttpStatus status;
}
