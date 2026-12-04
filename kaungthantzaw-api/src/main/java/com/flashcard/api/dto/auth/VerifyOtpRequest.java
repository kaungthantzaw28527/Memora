package com.flashcard.api.dto.auth; import jakarta.validation.constraints.*; public record VerifyOtpRequest(@NotBlank @Email String email,@NotBlank @Pattern(regexp="^[0-9]{6}$") String otp) {}
