package com.jagdamba.multistore.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.jagdamba.multistore.dto.OrderDto;
import com.jagdamba.multistore.service.OrderService;
import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")

public class OrderController {
    private final OrderService service;
    public OrderController(OrderService service) {
    	this.service=service;
    }

    @PostMapping
    public ResponseEntity<OrderDto> create(@RequestBody OrderDto dto) { return ResponseEntity.status(201).body(service.create(dto)); }

    @GetMapping
    public ResponseEntity<List<OrderDto>> list() { return ResponseEntity.ok(service.list()); }

    @GetMapping("/{id}")
    public ResponseEntity<OrderDto> get(@PathVariable Long id) { return ResponseEntity.ok(service.get(id)); }
}
