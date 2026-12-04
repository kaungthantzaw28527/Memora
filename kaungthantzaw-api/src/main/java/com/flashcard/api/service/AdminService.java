package com.flashcard.api.service;

import com.flashcard.api.entity.Category;
import com.flashcard.api.entity.Language;
import java.util.List;
import java.util.Map;

public interface AdminService {
    List<Map<String, Object>> users();
    Map<String, String> updateUserStatus(Long id, String status);
    Map<String, String> updateUserRole(Long id, String role);
    Map<String, String> moderateDeck(Long id, String status);
    Category createCategory(String name, String description);
    Language createLanguage(String name, String code);
}
