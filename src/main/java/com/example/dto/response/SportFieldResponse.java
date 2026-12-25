package com.example.dto.response;

import com.example.enums.SportFieldStatus;

import java.math.BigDecimal;

public record SportFieldResponse (
        Long id,
        String name,
        BigDecimal hourlyRate,
        SportFieldStatus status,
        SportResponse sport
) {}
