package com.jagdamba.multistore.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.modelmapper.ModelMapper;
import java.util.List;
import java.util.stream.Collectors;

import com.jagdamba.multistore.repository.ProductionBatchRepository;
import com.jagdamba.multistore.entity.ProductionBatch;
import com.jagdamba.multistore.dto.ProductionBatchDto;
import com.jagdamba.multistore.service.ProductionBatchService;

@Service
public class ProductionBatchServiceImpl implements ProductionBatchService {
    private final ProductionBatchRepository repository;
    private final ModelMapper mapper;
    public ProductionBatchServiceImpl(ProductionBatchRepository repository, ModelMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public ProductionBatchDto create(ProductionBatchDto dto) {
        var e = mapper.map(dto, ProductionBatch.class);
        e = repository.save(e);
        return mapper.map(e, ProductionBatchDto.class);
    }

    @Override
    public ProductionBatchDto get(Long id) {
        return repository.findById(id).map(e -> mapper.map(e, ProductionBatchDto.class)).orElse(null);
    }

    @Override
    public List<ProductionBatchDto> list() {
        return repository.findAll().stream().map(e -> mapper.map(e, ProductionBatchDto.class)).collect(Collectors.toList());
    }
}
