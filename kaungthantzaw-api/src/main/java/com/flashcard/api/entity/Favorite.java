package com.flashcard.api.entity;
import jakarta.persistence.*; import lombok.*; import java.time.LocalDateTime;
@Entity @Table(name="favorites",uniqueConstraints=@UniqueConstraint(name="uk_favorite_user_deck",columnNames={"user_id","deck_id"})) @Getter @Setter @NoArgsConstructor
public class Favorite { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="user_id",nullable=false) private User user; @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="deck_id",nullable=false) private Deck deck; private LocalDateTime createdAt; @PrePersist void c(){createdAt=LocalDateTime.now();} }
