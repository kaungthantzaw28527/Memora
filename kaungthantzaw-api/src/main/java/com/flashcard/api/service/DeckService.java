package com.flashcard.api.service;

import com.flashcard.api.dto.*;
import java.util.*;
import org.springframework.data.domain.Page;

public interface DeckService {
    DeckResponse create(DeckRequest r);
    DeckResponse update(Long id, DeckRequest r);
    void delete(Long id);
    DeckResponse publish(Long id);
    DeckResponse detail(Long id);
    Page<DeckResponse> explore(String q, Long category, Long source, Long target, int page, int size);
    List<DeckResponse> mine();
    void moderate(Long id, String status);
}
