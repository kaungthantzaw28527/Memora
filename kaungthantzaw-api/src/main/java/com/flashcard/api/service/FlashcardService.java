package com.flashcard.api.service;

import com.flashcard.api.dto.*;
import java.util.*;

public interface FlashcardService {
    List<FlashcardResponse> list(Long deckId);
    FlashcardResponse add(Long deckId, FlashcardRequest r);
    FlashcardResponse update(Long deckId, Long cardId, FlashcardRequest r);
    void delete(Long deckId, Long cardId);
}
