package com.example.dto.response;

import com.example.enums.BookingStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record BookingResponse (
        Long id,
        LocalDateTime startTime,
        LocalDateTime endTime,
        BigDecimal totalPrice,
        BookingStatus status,
        LocalDateTime createdAt,
        UserResponse user,
        SportFieldResponse sportField
) {}
