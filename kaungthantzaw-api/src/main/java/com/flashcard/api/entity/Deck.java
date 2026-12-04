package com.flashcard.api.entity;
import com.flashcard.api.enums.*; import jakarta.persistence.*; import lombok.*; import java.time.LocalDateTime;
@Entity @Table(name="decks",indexes={@Index(name="idx_decks_public",columnList="visibility,status")}) @Getter @Setter @NoArgsConstructor
public class Deck { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @Column(nullable=false,length=150) private String title; @Column(columnDefinition="TEXT") private String description; @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private Visibility visibility=Visibility.PRIVATE; @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private DeckStatus status=DeckStatus.DRAFT;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="user_id",nullable=false) private User user;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="category_id",nullable=false) private Category category;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="source_language_id",nullable=false) private Language sourceLanguage;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="target_language_id",nullable=false) private Language targetLanguage;
 private LocalDateTime publishedAt; private LocalDateTime createdAt; private LocalDateTime updatedAt;
 @PrePersist void c(){createdAt=updatedAt=LocalDateTime.now();} @PreUpdate void u(){updatedAt=LocalDateTime.now();}
}
