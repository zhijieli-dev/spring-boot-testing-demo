package com.example.exception;

public record ErrorResponse (
        Integer code,
        String message
) {}
