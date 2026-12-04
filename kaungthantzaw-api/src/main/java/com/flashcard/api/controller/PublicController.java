package com.flashcard.api.controller;

import com.flashcard.api.entity.Category;
import com.flashcard.api.entity.Language;
import com.flashcard.api.dto.DeckResponse;
import com.flashcard.api.dto.FlashcardResponse;
import com.flashcard.api.service.CommunityService;
import com.flashcard.api.service.DeckService;
import com.flashcard.api.service.FlashcardService;
import com.flashcard.api.repository.CategoryRepository;
import com.flashcard.api.repository.LanguageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/public")
@RequiredArgsConstructor
public class PublicController {

    private final DeckService decks;
    private final FlashcardService cards;
    private final CategoryRepository categories;
    private final LanguageRepository languages;
    private final CommunityService community;

    @GetMapping("/decks")
    public Page<DeckResponse> explore(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Long sourceLanguageId,
            @RequestParam(required = false) Long targetLanguageId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size) {
        return decks.explore(q, categoryId, sourceLanguageId, targetLanguageId, page, size);
    }

    @GetMapping("/decks/{id}")
    public DeckResponse detail(@PathVariable Long id) {
        return decks.detail(id);
    }

    @GetMapping("/decks/{id}/flashcards")
    public List<FlashcardResponse> cards(@PathVariable Long id) {
        return cards.list(id);
    }

    @GetMapping("/categories")
    public List<Category> categories() {
        return categories.findByActiveTrueOrderByNameAsc();
    }

    @GetMapping("/languages")
    public List<Language> languages() {
        return languages.findByActiveTrueOrderByNameAsc();
    }

    @GetMapping("/decks/{id}/ratings")
    public List<Map<String, Object>> ratings(@PathVariable Long id) {
        return community.ratings(id);
    }
}
