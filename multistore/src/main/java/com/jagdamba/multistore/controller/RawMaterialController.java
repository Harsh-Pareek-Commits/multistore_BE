package com.jagdamba.multistore.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.jagdamba.multistore.dto.RawMaterialDto;
import com.jagdamba.multistore.service.RawMaterialService;
import java.util.List;

@RestController
@RequestMapping("/api/v1/rawmaterials")
public class RawMaterialController {
    private final RawMaterialService service;
    public RawMaterialController(RawMaterialService service) {
    	this.service=service;
    }

    @PostMapping
    public ResponseEntity<RawMaterialDto> create(@RequestBody RawMaterialDto dto) { return ResponseEntity.status(201).body(service.create(dto)); }

    @GetMapping
    public ResponseEntity<List<RawMaterialDto>> list() { return ResponseEntity.ok(service.list()); }

    @GetMapping("/{id}")
    public ResponseEntity<RawMaterialDto> get(@PathVariable Long id) { return ResponseEntity.ok(service.get(id)); }
}
