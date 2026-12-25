package com.example.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserRequest (
        @NotBlank(message = "name can't be blank")
        @Size(max = 100)
        String name,

        @NotBlank(message = "email can't be blank")
        @Email
        @Size(max = 150)
        String email
) {}
