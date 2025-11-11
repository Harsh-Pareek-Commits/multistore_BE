package com.jagdamba.multistore.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.jagdamba.multistore.dto.InvoiceDto;
import com.jagdamba.multistore.service.InvoiceService;
import java.util.List;

@RestController
@RequestMapping("/api/v1/invoices")

public class InvoiceController {
    private final InvoiceService service;
    public InvoiceController(InvoiceService service) {
    	this.service=service;
    }

    @PostMapping
    public ResponseEntity<InvoiceDto> create(@RequestBody InvoiceDto dto) { return ResponseEntity.status(201).body(service.create(dto)); }

    @GetMapping
    public ResponseEntity<List<InvoiceDto>> list() { return ResponseEntity.ok(service.list()); }

    @GetMapping("/{id}")
    public ResponseEntity<InvoiceDto> get(@PathVariable Long id) { return ResponseEntity.ok(service.get(id)); }
}
