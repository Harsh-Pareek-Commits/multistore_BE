package com.jagdamba.multistore.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.modelmapper.ModelMapper;
import java.util.List;
import java.util.stream.Collectors;

import com.jagdamba.multistore.repository.StockRepository;
import com.jagdamba.multistore.entity.Stock;
import com.jagdamba.multistore.dto.StockDto;
import com.jagdamba.multistore.service.StockService;

@Service
public class StockServiceImpl implements StockService {
    private final StockRepository repository;
    private final ModelMapper mapper;
    public StockServiceImpl(StockRepository repository, ModelMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }
    @Override
    public StockDto create(StockDto dto) {
        var e = mapper.map(dto, Stock.class);
        e = repository.save(e);
        return mapper.map(e, StockDto.class);
    }

    @Override
    public StockDto get(Long id) {
        return repository.findById(id).map(e -> mapper.map(e, StockDto.class)).orElse(null);
    }

    @Override
    public List<StockDto> list() {
        return repository.findAll().stream().map(e -> mapper.map(e, StockDto.class)).collect(Collectors.toList());
    }
}
