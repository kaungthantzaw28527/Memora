package com.flashcard.api.dto.auth; import jakarta.validation.constraints.*; public record ForgotPasswordRequest(@NotBlank @Email String email) {}
