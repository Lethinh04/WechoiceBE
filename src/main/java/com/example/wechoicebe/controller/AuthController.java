package com.example.wechoicebe.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final com.example.wechoicebe.service.AuthService authService;

    @PostMapping("/google")
    public Map<String, String> loginGoogle(@RequestBody Map<String, String> body) {
        String token = body.get("token");
        String jwt = authService.loginWithGoogle(token);
        return Map.of("accessToken", jwt);
    }
}
