package com.example.productservice.controller;

import com.example.productservice.forms.LoginForm;
import com.example.productservice.security.JwtUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Authentication API", description = "Generate JWT tokens for secure operations")
@RestController
@RequiredArgsConstructor
public class AuthController {

    private final JwtUtil jwtUtil;

    @PostMapping("/api/auth/login")
    @Operation(summary = "Generate JWT token for authentication")
    public ResponseEntity<TokenResponse> login(
            @RequestBody LoginForm loginForm) {

        String token = jwtUtil.generateToken(loginForm.getUsername());

        TokenResponse tokenResponse = new TokenResponse();
        tokenResponse.setToken(token);

        return ResponseEntity.ok(tokenResponse);
    }

    @Data
    public static class TokenResponse {
        private String token;
    }
}
