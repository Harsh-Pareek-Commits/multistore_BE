package com.jagdamba.multistore.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.modelmapper.ModelMapper;
import java.util.List;
import java.util.stream.Collectors;

import com.jagdamba.multistore.repository.OrderRepository;
import com.jagdamba.multistore.entity.Order;
import com.jagdamba.multistore.dto.OrderDto;
import com.jagdamba.multistore.service.OrderService;

@Service
public class OrderServiceImpl implements OrderService {
    private final OrderRepository repository;
    private final ModelMapper mapper;
    public OrderServiceImpl(OrderRepository repository, ModelMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public OrderDto create(OrderDto dto) {
        var e = mapper.map(dto, Order.class);
        e = repository.save(e);
        return mapper.map(e, OrderDto.class);
    }

    @Override
    public OrderDto get(Long id) {
        return repository.findById(id).map(e -> mapper.map(e, OrderDto.class)).orElse(null);
    }

    @Override
    public List<OrderDto> list() {
        return repository.findAll().stream().map(e -> mapper.map(e, OrderDto.class)).collect(Collectors.toList());
    }
}
