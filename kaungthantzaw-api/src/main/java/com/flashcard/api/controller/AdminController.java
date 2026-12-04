package com.flashcard.api.controller;

import com.flashcard.api.dto.AdminStatusRequest;
import com.flashcard.api.entity.Category;
import com.flashcard.api.entity.Language;
import com.flashcard.api.service.AdminService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/users")
    public List<Map<String, Object>> users() {
        return adminService.users();
    }

    @PatchMapping("/users/{id}/status")
    public Map<String, String> userStatus(
            @PathVariable Long id,
            @Valid @RequestBody AdminStatusRequest request) {
        return adminService.updateUserStatus(id, request.status());
    }

    @PatchMapping("/users/{id}/role")
    public Map<String, String> userRole(
            @PathVariable Long id,
            @Valid @RequestBody AdminStatusRequest request) {
        return adminService.updateUserRole(id, request.status());
    }

    @PatchMapping("/decks/{id}/moderation")
    public Map<String, String> moderate(
            @PathVariable Long id,
            @Valid @RequestBody AdminStatusRequest request) {
        return adminService.moderateDeck(id, request.status());
    }

    @PostMapping("/categories")
    public Category createCategory(@RequestBody Map<String, String> request) {
        return adminService.createCategory(request.get("name"), request.get("description"));
    }

    @PostMapping("/languages")
    public Language createLanguage(@RequestBody Map<String, String> request) {
        return adminService.createLanguage(request.get("name"), request.get("code"));
    }
}
