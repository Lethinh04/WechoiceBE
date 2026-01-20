package com.example.wechoicebe.service;

import com.example.wechoicebe.entity.User;
import com.example.wechoicebe.repository.UserRepository;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User findOrCreateGoogleUser(GoogleIdToken.Payload payload) {

        return userRepository.findByEmail(payload.getEmail())
                .orElseGet(() -> {
                    User u = new User();
                    u.setEmail(payload.getEmail());
                    u.setFullName((String) payload.get("name"));
                    u.setAvatarUrl((String) payload.get("picture"));
                    u.setProvider("GOOGLE");
                    u.setProviderId(payload.getSubject());
                    u.setRole("USER");
                    u.setIsActive(true);
                    u.setCreatedAt(LocalDateTime.now());
                    return userRepository.save(u);
                });
    }
}
