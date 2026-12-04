package com.flashcard.api.entity;
import jakarta.persistence.*; import lombok.*; import java.time.LocalDateTime;
@Entity @Table(name="languages") @Getter @Setter @NoArgsConstructor
public class Language { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @Column(nullable=false,unique=true,length=100) private String name; @Column(nullable=false,unique=true,length=10) private String code; @Column(nullable=false) private boolean active=true; private LocalDateTime createdAt; private LocalDateTime updatedAt; @PrePersist void c(){createdAt=updatedAt=LocalDateTime.now();} @PreUpdate void u(){updatedAt=LocalDateTime.now();} }
