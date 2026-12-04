package com.flashcard.api.dto.auth; import jakarta.validation.constraints.*; public record LoginRequest(@NotBlank String emailOrUsername,@NotBlank String password) {}
