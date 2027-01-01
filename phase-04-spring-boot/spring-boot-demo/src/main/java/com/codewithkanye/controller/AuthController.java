
package com.codewithkanye.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codewithkanye.dto.LoginRequest;
import com.codewithkanye.dto.LoginResponse;
import com.codewithkanye.dto.RegisterRequest;
import com.codewithkanye.dto.RegisterResponse;
import com.codewithkanye.model.AppUser;
import com.codewithkanye.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(
            @Valid @RequestBody RegisterRequest request) {

        AppUser user = authService.register(request);

        RegisterResponse response = new RegisterResponse(
            user.getId(),
            user.getUsername(),
            user.getEmail(),
            user.getRole(),
            "Registration successful"
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request) {
            
        String username = authService.login(request);
            
        LoginResponse response = new LoginResponse(
            username,
            "Login successful"
        );
    
        return ResponseEntity.ok(response);
    }
}