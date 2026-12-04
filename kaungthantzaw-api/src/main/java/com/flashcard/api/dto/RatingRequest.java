package com.flashcard.api.dto; import jakarta.validation.constraints.*; public record RatingRequest(@Min(1) @Max(5) int stars,@Size(max=1000) String comment) {}
