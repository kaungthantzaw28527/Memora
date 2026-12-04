package com.flashcard.api.entity;
import jakarta.persistence.*; import lombok.*; import java.time.LocalDateTime;
@Entity @Table(name="user_joined_decks",uniqueConstraints=@UniqueConstraint(name="uk_join_user_deck",columnNames={"user_id","deck_id"})) @Getter @Setter @NoArgsConstructor
public class UserJoinedDeck { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="user_id",nullable=false) private User user; @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="deck_id",nullable=false) private Deck deck; private LocalDateTime joinedAt; @PrePersist void c(){joinedAt=LocalDateTime.now();} }
