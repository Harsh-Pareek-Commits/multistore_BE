package com.jagdamba.multistore.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.jagdamba.multistore.dto.UserDto;
import com.jagdamba.multistore.service.UserService;
import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserService service;
    public UserController(UserService service) {
    	this.service=service;
    }

    @PostMapping
    public ResponseEntity<UserDto> create(@RequestBody UserDto dto) { return ResponseEntity.status(201).body(service.create(dto)); }

    @GetMapping
    public ResponseEntity<List<UserDto>> list() { return ResponseEntity.ok(service.list()); }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> get(@PathVariable Long id) { return ResponseEntity.ok(service.get(id)); }
}
