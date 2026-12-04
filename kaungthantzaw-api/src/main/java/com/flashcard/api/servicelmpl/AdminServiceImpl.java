package com.flashcard.api.servicelmpl;

import com.flashcard.api.entity.Category;
import com.flashcard.api.entity.Language;
import com.flashcard.api.entity.User;
import com.flashcard.api.enums.DeckStatus;
import com.flashcard.api.enums.UserRole;
import com.flashcard.api.enums.UserStatus;
import com.flashcard.api.repository.CategoryRepository;
import com.flashcard.api.repository.LanguageRepository;
import com.flashcard.api.repository.UserRepository;
import com.flashcard.api.service.AdminService;
import com.flashcard.api.service.DeckService;
import com.flashcard.api.util.ApiException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final UserRepository users;
    private final CategoryRepository categories;
    private final LanguageRepository languages;
    private final DeckService decks;

    @Override
    @Transactional(readOnly = true)
    public List<Map<String, Object>> users() {
        return users.findAll().stream()
                .map(user -> Map.<String, Object>of(
                        "id", user.getId(),
                        "username", user.getUsername(),
                        "email", user.getEmail(),
                        "role", user.getRole().name(),
                        "status", user.getStatus().name(),
                        "emailVerified", user.isEmailVerified()))
                .toList();
    }

    @Override
    @Transactional
    public Map<String, String> updateUserStatus(Long id, String status) {
        User user = users.findById(id)
                .orElseThrow(() -> ApiException.notFound("User not found"));
        try {
            user.setStatus(UserStatus.valueOf(status.toUpperCase()));
        } catch (RuntimeException ex) {
            throw ApiException.badRequest("Invalid user status");
        }
        users.save(user);
        return Map.of("message", "User status updated");
    }

    @Override
    @Transactional
    public Map<String, String> updateUserRole(Long id, String role) {
        User user = users.findById(id)
                .orElseThrow(() -> ApiException.notFound("User not found"));
        try {
            user.setRole(UserRole.valueOf(role.toUpperCase()));
        } catch (RuntimeException ex) {
            throw ApiException.badRequest("Role must be USER or ADMIN");
        }
        users.save(user);
        return Map.of("message", "User role updated");
    }

    @Override
    @Transactional
    public Map<String, String> moderateDeck(Long id, String status) {
        decks.moderate(id, status);
        return Map.of("message", "Deck moderation status updated");
    }

    @Override
    @Transactional
    public Category createCategory(String name, String description) {
        String cleanName = name == null ? "" : name.trim();
        if (cleanName.isBlank() || categories.existsByNameIgnoreCase(cleanName)) {
            throw ApiException.badRequest("Category name is required and must be unique");
        }
        Category category = new Category();
        category.setName(cleanName);
        category.setDescription(description);
        return categories.save(category);
    }

    @Override
    @Transactional
    public Language createLanguage(String name, String code) {
        String cleanName = name == null ? "" : name.trim();
        String cleanCode = code == null ? "" : code.trim().toLowerCase();
        if (cleanName.isBlank() || cleanCode.isBlank()
                || languages.findByCodeIgnoreCase(cleanCode).isPresent()) {
            throw ApiException.badRequest("Unique language name and code are required");
        }
        Language language = new Language();
        language.setName(cleanName);
        language.setCode(cleanCode);
        return languages.save(language);
    }
}
