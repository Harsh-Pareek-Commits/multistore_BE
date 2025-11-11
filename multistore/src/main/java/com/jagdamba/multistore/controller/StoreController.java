package com.jagdamba.multistore.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.jagdamba.multistore.dto.StoreDto;
import com.jagdamba.multistore.service.StoreService;
import java.util.List;

@RestController
@RequestMapping("/api/v1/stores")

public class StoreController {
    private final StoreService service;
    public StoreController(StoreService service) {
    	this.service=service;
    }

    @PostMapping
    public ResponseEntity<StoreDto> create(@RequestBody StoreDto dto) { return ResponseEntity.status(201).body(service.create(dto)); }

    @GetMapping
    public ResponseEntity<List<StoreDto>> list() { return ResponseEntity.ok(service.list()); }

    @GetMapping("/{id}")
    public ResponseEntity<StoreDto> get(@PathVariable Long id) { return ResponseEntity.ok(service.get(id)); }
}
