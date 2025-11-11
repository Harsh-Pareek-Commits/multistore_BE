package com.jagdamba.multistore.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.jagdamba.multistore.dto.StockDto;
import com.jagdamba.multistore.service.StockService;
import java.util.List;

@RestController
@RequestMapping("/api/v1/stocks")
public class StockController {
    private final StockService service;
    public StockController(StockService service) {
    	this.service=service;
    }

    @PostMapping
    public ResponseEntity<StockDto> create(@RequestBody StockDto dto) { return ResponseEntity.status(201).body(service.create(dto)); }

    @GetMapping
    public ResponseEntity<List<StockDto>> list() { return ResponseEntity.ok(service.list()); }

    @GetMapping("/{id}")
    public ResponseEntity<StockDto> get(@PathVariable Long id) { return ResponseEntity.ok(service.get(id)); }
}
