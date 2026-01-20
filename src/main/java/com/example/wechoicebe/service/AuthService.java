package com.example.wechoicebe.service;

import com.example.wechoicebe.entity.User;
import com.example.wechoicebe.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final GoogleAuthService googleAuthService;
    private final JwtService jwtService;

    public String loginWithGoogle(String idToken) {

        var payload = googleAuthService.verify(idToken);
        if (payload == null) {
            throw new RuntimeException("Invalid Google token");
        }

        String email = payload.getEmail();

        User user = userRepository.findByEmail(email)
                .orElseGet(() -> {
                    User u = new User();
                    u.setEmail(email);
                    u.setFullName((String) payload.get("name"));
                    u.setAvatarUrl((String) payload.get("picture"));
                    u.setProvider("GOOGLE");
                    u.setProviderId(payload.getSubject());
                    u.setRole("USER");
                    u.setIsActive(true);
                    u.setCreatedAt(LocalDateTime.now());
                    return userRepository.save(u);
                });

        return jwtService.generateToken(user);
    }
}
