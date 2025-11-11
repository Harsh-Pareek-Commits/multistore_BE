package com.jagdamba.multistore.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.jagdamba.multistore.dto.SupplierDto;
import com.jagdamba.multistore.service.SupplierService;
import java.util.List;

@RestController
@RequestMapping("/api/v1/suppliers")
public class SupplierController {
    private final SupplierService service;
    public SupplierController(SupplierService service) {
    	this.service=service;
    }

    @PostMapping
    public ResponseEntity<SupplierDto> create(@RequestBody SupplierDto dto) { return ResponseEntity.status(201).body(service.create(dto)); }

    @GetMapping
    public ResponseEntity<List<SupplierDto>> list() { return ResponseEntity.ok(service.list()); }

    @GetMapping("/{id}")
    public ResponseEntity<SupplierDto> get(@PathVariable Long id) { return ResponseEntity.ok(service.get(id)); }
}
