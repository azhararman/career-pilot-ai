package com.careerpilot.auth.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "refresh_tokens")
@Getter
@Setter
public class RefreshToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 500)
    private String token;

    @Column(nullable = false)
    private Instant expiryDate;

    @Column(nullable = false)
    private boolean revoked = false;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @PrePersist
    public void prePersist() {
        createdAt = Instant.now();
    }

    public RefreshToken() {
    }
    public static RefreshToken create(
            String token,
            Instant expiryDate,
            User user) {

        RefreshToken refreshToken = new RefreshToken();
        refreshToken.token = token;
        refreshToken.expiryDate = expiryDate;
        refreshToken.revoked = false;
        refreshToken.user = user;

        return refreshToken;
    }
    // Getters and Setters
}