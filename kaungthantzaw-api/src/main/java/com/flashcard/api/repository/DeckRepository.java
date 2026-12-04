package com.flashcard.api.repository;

import com.flashcard.api.entity.Deck;
import com.flashcard.api.enums.DeckStatus;
import com.flashcard.api.enums.Visibility;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface DeckRepository extends JpaRepository<Deck, Long> {

    List<Deck> findByUserIdAndStatusNotOrderByUpdatedAtDesc(Long userId, DeckStatus status);

    Optional<Deck> findByIdAndUserId(Long id, Long userId);

    Page<Deck> findByVisibilityAndStatus(Visibility visibility, DeckStatus status, Pageable pageable);

    Page<Deck> findByVisibilityAndStatusAndTitleContainingIgnoreCase(
            Visibility visibility, DeckStatus status, String title, Pageable pageable);

    Page<Deck> findByVisibilityAndStatusAndCategoryId(
            Visibility visibility, DeckStatus status, Long categoryId, Pageable pageable);

    Page<Deck> findByVisibilityAndStatusAndSourceLanguageIdAndTargetLanguageId(
            Visibility visibility, DeckStatus status, Long source, Long target, Pageable pageable);

    List<Deck> findByUserId(Long userId);

    @Query("""
            select d from Deck d
            where d.visibility = :visibility
              and d.status = :status
              and (:query is null or lower(d.title) like lower(concat('%', :query, '%')))
              and (:categoryId is null or d.category.id = :categoryId)
              and (:sourceLanguageId is null or d.sourceLanguage.id = :sourceLanguageId)
              and (:targetLanguageId is null or d.targetLanguage.id = :targetLanguageId)
            """)
    Page<Deck> searchPublicDecks(
            @Param("visibility") Visibility visibility,
            @Param("status") DeckStatus status,
            @Param("query") String query,
            @Param("categoryId") Long categoryId,
            @Param("sourceLanguageId") Long sourceLanguageId,
            @Param("targetLanguageId") Long targetLanguageId,
            Pageable pageable);
}
