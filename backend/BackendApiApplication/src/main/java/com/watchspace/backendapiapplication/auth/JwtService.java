package com.watchspace.backendapiapplication.auth;

import com.watchspace.backendapiapplication.users.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

    @Service
    public class JwtService {

        @Value("${app.jwt.secret}")
        private String secret;

        @Value("${app.jwt.access-token-expiration-ms}")
        private long expirationMs;

        private SecretKey getKey() {
            return Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
        }

        public String generateAccessToken(User user) {
            Date now = new Date();
            return Jwts.builder()
                    .subject(user.getEmail())
                    .claim("userId", user.getId())
                    .claim("role", user.getRole().name())
                    .issuedAt(now)
                    .expiration(new Date(now.getTime() + expirationMs))
                    .signWith(getKey())
                    .compact();
        }

        public Claims extractClaims(String token) {
            return Jwts.parser()
                    .verifyWith(getKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        }

        public String extractEmail(String token) {
            return extractClaims(token).getSubject();
        }

}
