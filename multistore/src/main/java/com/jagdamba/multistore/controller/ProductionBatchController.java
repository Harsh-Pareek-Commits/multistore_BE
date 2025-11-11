package com.jagdamba.multistore.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.jagdamba.multistore.dto.ProductionBatchDto;
import com.jagdamba.multistore.service.ProductionBatchService;
import java.util.List;

@RestController
@RequestMapping("/api/v1/productionbatchs")
public class ProductionBatchController {
    private final ProductionBatchService service;
    public ProductionBatchController(ProductionBatchService service) {
    	this.service=service;
    }

    @PostMapping
    public ResponseEntity<ProductionBatchDto> create(@RequestBody ProductionBatchDto dto) { return ResponseEntity.status(201).body(service.create(dto)); }

    @GetMapping
    public ResponseEntity<List<ProductionBatchDto>> list() { return ResponseEntity.ok(service.list()); }

    @GetMapping("/{id}")
    public ResponseEntity<ProductionBatchDto> get(@PathVariable Long id) { return ResponseEntity.ok(service.get(id)); }
}
