package com.example.exception.booking;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@RequiredArgsConstructor
@Getter
public enum BookingExceptionEnum {
    BOOKING_NOT_FOUND(4000, "Booking not found", HttpStatus.NOT_FOUND),
    BOOKING_ALREADY_EXISTS(4001, "Booking already exists", HttpStatus.CONFLICT),
    BOOKING_VALUE_NOT_CORRECT(4002, "Booking value not correct", HttpStatus.BAD_REQUEST),
    BOOKING_FIELD_STATUS_NOT_CORRECT(4003, "Booking field status not correct", HttpStatus.BAD_REQUEST),
    BOOKING_INVALID_BOOKING_FILTER(4004, "Provide either userId or sportFieldId, but not both", HttpStatus.BAD_REQUEST);

    private final Integer code;
    private final String message;
    private final HttpStatus status;
}
