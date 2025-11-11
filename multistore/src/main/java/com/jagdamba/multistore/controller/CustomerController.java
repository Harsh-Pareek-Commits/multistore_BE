package com.jagdamba.multistore.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.jagdamba.multistore.dto.CustomerDto;
import com.jagdamba.multistore.service.CustomerService;
import java.util.List;

@RestController
@RequestMapping("/api/v1/customers")

public class CustomerController {
    private final CustomerService service;
    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CustomerDto> create(@RequestBody CustomerDto dto) { return ResponseEntity.status(201).body(service.create(dto)); }

    @GetMapping
    public ResponseEntity<List<CustomerDto>> list() { return ResponseEntity.ok(service.list()); }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerDto> get(@PathVariable Long id) { return ResponseEntity.ok(service.get(id)); }
}
