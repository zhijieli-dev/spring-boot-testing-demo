package com.example.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SportRequest (
        @NotBlank(message = "name can't be blank")
        @Size(max = 50)
        String name
) {}
