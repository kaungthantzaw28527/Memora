package com.flashcard.api.dto; import jakarta.validation.constraints.*; public record StudyStartRequest(@Min(1) @Max(500) Integer questionLimit) {}
