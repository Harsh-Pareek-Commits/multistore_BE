package com.jagdamba.multistore.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.modelmapper.ModelMapper;
import java.util.List;
import java.util.stream.Collectors;

import com.jagdamba.multistore.repository.SupplierRepository;
import com.jagdamba.multistore.entity.Supplier;
import com.jagdamba.multistore.dto.SupplierDto;
import com.jagdamba.multistore.service.SupplierService;

@Service
public class SupplierServiceImpl implements SupplierService {
    private final SupplierRepository repository;
    private final ModelMapper mapper;
    public SupplierServiceImpl(SupplierRepository repository, ModelMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }
    @Override
    public SupplierDto create(SupplierDto dto) {
        var e = mapper.map(dto, Supplier.class);
        e = repository.save(e);
        return mapper.map(e, SupplierDto.class);
    }

    @Override
    public SupplierDto get(Long id) {
        return repository.findById(id).map(e -> mapper.map(e, SupplierDto.class)).orElse(null);
    }

    @Override
    public List<SupplierDto> list() {
        return repository.findAll().stream().map(e -> mapper.map(e, SupplierDto.class)).collect(Collectors.toList());
    }
}
