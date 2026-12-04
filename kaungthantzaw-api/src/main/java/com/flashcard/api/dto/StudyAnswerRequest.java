package com.flashcard.api.dto; import jakarta.validation.constraints.*; public record StudyAnswerRequest(@NotNull Long flashcardId,@NotBlank String answer) {}
