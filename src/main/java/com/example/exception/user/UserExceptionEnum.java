package com.example.exception.user;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@RequiredArgsConstructor
@Getter
public enum UserExceptionEnum {
    USER_NOT_FOUND(2000, "User not found", HttpStatus.NOT_FOUND),
    EMAIL_ALREADY_EXISTS(2001, "Email already exists", HttpStatus.CONFLICT);

    private final Integer code;
    private final String message;
    private final HttpStatus status;
}
