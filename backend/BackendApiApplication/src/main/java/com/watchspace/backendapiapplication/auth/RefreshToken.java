package com.watchspace.backendapiapplication.auth;

import com.watchspace.backendapiapplication.users.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name ="refresh_tokens")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RefreshToken {

        @Id
        @GeneratedValue(strategy = GenerationType.UUID)
        private UUID id;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "user_id", nullable = false)
        private User user;

        @Column(name = "token_hash", nullable = false, unique = true)
        private String tokenHash;

        @Column(name = "expires_at", nullable = false)
        private LocalDateTime expiresAt;

        @Column(nullable = false)
        private boolean revoked;

        @Column(name = "created_at", nullable = false, updatable = false)
        private LocalDateTime createdAt;

        @PrePersist
        void onCreate() {
            createdAt = LocalDateTime.now();
        }


}
