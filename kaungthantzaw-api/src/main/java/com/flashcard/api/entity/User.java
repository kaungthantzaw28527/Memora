package com.flashcard.api.entity;
import com.flashcard.api.enums.*; import jakarta.persistence.*; import lombok.*; import java.time.LocalDateTime;
@Entity @Table(name="users", indexes={@Index(name="idx_users_email",columnList="email")}) @Getter @Setter @NoArgsConstructor
public class User {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true,length=50) private String username;
 @Column(nullable=false,unique=true,length=150) private String email;
 @Column(nullable=false,length=255) private String passwordHash;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private UserRole role=UserRole.USER;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=30) private UserStatus status=UserStatus.PENDING_VERIFICATION;
 @Column(nullable=false) private boolean emailVerified=false;
 @Column(length=100) private String otpHash;
 private LocalDateTime otpExpiresAt;
 @Column(length=100) private String resetTokenHash;
 private LocalDateTime resetTokenExpiresAt;
 private LocalDateTime createdAt; private LocalDateTime updatedAt;
 @PrePersist void create(){createdAt=updatedAt=LocalDateTime.now();}
 @PreUpdate void update(){updatedAt=LocalDateTime.now();}
}
