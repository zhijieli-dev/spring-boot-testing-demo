package com.example.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record SportFieldRequest (
        @NotBlank(message = "name can't be blank")
        @Size(max = 100)
        String name,

        @NotNull
        @Positive
        BigDecimal hourlyRate,

        @NotNull
        @Positive
        Long sportId
) {}
