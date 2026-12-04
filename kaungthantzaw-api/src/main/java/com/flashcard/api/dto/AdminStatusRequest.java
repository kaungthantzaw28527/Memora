package com.flashcard.api.dto; import jakarta.validation.constraints.*; public record AdminStatusRequest(@NotBlank String status) {}
