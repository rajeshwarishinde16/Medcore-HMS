package com.watchspace.backendapiapplication.users;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

        private final UserRepository userRepository;

        @GetMapping("/me")
        public ResponseEntity<?> me(Authentication authentication) {
            String email = authentication.getName();

            return userRepository.findByEmail(email)
                    .<ResponseEntity<?>>map(user -> ResponseEntity.ok(Map.of(
                            "id", user.getId(),
                            "email", user.getEmail(),
                            "role", user.getRole().name()
                    )))
                    .orElseGet(() -> ResponseEntity.status(404).body(Map.of("error", "User not found")));
        }

}
