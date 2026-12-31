
package com.codewithkanye.controller;

import com.codewithkanye.dto.RegisterRequest;
import com.codewithkanye.dto.RegisterResponse;
import com.codewithkanye.model.AppUser;
import com.codewithkanye.service.AuthService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
}