package com.jagdamba.multistore.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.modelmapper.ModelMapper;
import java.util.List;
import java.util.stream.Collectors;
import com.jagdamba.multistore.repository.RawMaterialRepository;
import com.jagdamba.multistore.entity.RawMaterial;
import com.jagdamba.multistore.dto.RawMaterialDto;
import com.jagdamba.multistore.service.RawMaterialService;

@Service

public class RawMaterialServiceImpl implements RawMaterialService {
    private final RawMaterialRepository repository;
    private final ModelMapper mapper;
    public RawMaterialServiceImpl(RawMaterialRepository repository, ModelMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public RawMaterialDto create(RawMaterialDto dto) {
        var e = mapper.map(dto, RawMaterial.class);
        e = repository.save(e);
        return mapper.map(e, RawMaterialDto.class);
    }

    @Override
    public RawMaterialDto get(Long id) {
        return repository.findById(id).map(e -> mapper.map(e, RawMaterialDto.class)).orElse(null);
    }

    @Override
    public List<RawMaterialDto> list() {
        return repository.findAll().stream().map(e -> mapper.map(e, RawMaterialDto.class)).collect(Collectors.toList());
    }
}
