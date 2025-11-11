package com.jagdamba.multistore.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.jagdamba.multistore.dto.UserDto;
import com.jagdamba.multistore.service.AuthService;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final AuthService authService;
    public AuthController(AuthService authService) {
        this.authService = authService;
    }
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserDto dto) {
        return ResponseEntity.ok(authService.login(dto.getUsername(), dto.getPassword()));
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserDto dto) {
        authService.register(dto);
        return ResponseEntity.status(201).build();
    }
}
