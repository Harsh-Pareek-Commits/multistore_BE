package com.jagdamba.multistore.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.modelmapper.ModelMapper;
import java.util.List;
import java.util.stream.Collectors;
import com.jagdamba.multistore.repository.ProductRepository;
import com.jagdamba.multistore.entity.Product;
import com.jagdamba.multistore.dto.ProductDto;
import com.jagdamba.multistore.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {
    private final ProductRepository repository;
    private final ModelMapper mapper;
    public ProductServiceImpl(ProductRepository repository, ModelMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }


    @Override
    public ProductDto create(ProductDto dto) {
        var e = mapper.map(dto, Product.class);
        e = repository.save(e);
        return mapper.map(e, ProductDto.class);
    }

    @Override
    public ProductDto get(Long id) {
        return repository.findById(id).map(e -> mapper.map(e, ProductDto.class)).orElse(null);
    }

    @Override
    public List<ProductDto> list() {
        return repository.findAll().stream().map(e -> mapper.map(e, ProductDto.class)).collect(Collectors.toList());
    }
}
