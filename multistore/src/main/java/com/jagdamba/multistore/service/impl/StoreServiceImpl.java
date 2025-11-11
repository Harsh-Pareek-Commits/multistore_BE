package com.jagdamba.multistore.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.modelmapper.ModelMapper;
import java.util.List;
import java.util.stream.Collectors;

import com.jagdamba.multistore.repository.StoreRepository;
import com.jagdamba.multistore.entity.Store;
import com.jagdamba.multistore.dto.StoreDto;
import com.jagdamba.multistore.service.StoreService;

@Service
public class StoreServiceImpl implements StoreService {
    private final StoreRepository repository;
    private final ModelMapper mapper;
    public StoreServiceImpl(StoreRepository repository, ModelMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }
    @Override
    public StoreDto create(StoreDto dto) {
        var e = mapper.map(dto, Store.class);
        e = repository.save(e);
        return mapper.map(e, StoreDto.class);
    }

    @Override
    public StoreDto get(Long id) {
        return repository.findById(id).map(e -> mapper.map(e, StoreDto.class)).orElse(null);
    }

    @Override
    public List<StoreDto> list() {
        return repository.findAll().stream().map(e -> mapper.map(e, StoreDto.class)).collect(Collectors.toList());
    }
}
