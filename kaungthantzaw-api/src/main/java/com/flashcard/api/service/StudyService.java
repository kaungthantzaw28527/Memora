package com.flashcard.api.service;

import com.flashcard.api.dto.*;
import java.util.*;

public interface StudyService {
    Map<String,Object> start(Long deckId, Integer limit);
    Map<String,Object> answer(Long sessionId, StudyAnswerRequest r);
    StudySessionResponse complete(Long id, Integer seconds);
    List<StudySessionResponse> history();
    Map<String,Object> stats();
}
