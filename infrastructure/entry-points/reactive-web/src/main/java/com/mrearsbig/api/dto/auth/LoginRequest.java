package com.mrearsbig.api.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginRequest(
        @NotBlank(message = "The email is required")
        @Email(message = "The email format is invalid")
        String email,
        @NotBlank(message = "The password is required")
        @Size(min = 8, max = 100, message = "The password must be between 8 and 100 characters")
        String password) {

}