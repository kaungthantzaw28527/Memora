package com.flashcard.api.dto.auth; import jakarta.validation.constraints.*; public record ResendOtpRequest(@NotBlank @Email String email) {}
