package com.jagdamba.multistore.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.modelmapper.ModelMapper;
import java.util.List;
import java.util.stream.Collectors;
import com.jagdamba.multistore.repository.CustomerRepository;
import com.jagdamba.multistore.entity.Customer;
import com.jagdamba.multistore.dto.CustomerDto;
import com.jagdamba.multistore.service.CustomerService;

@Service
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository repository;
    private final ModelMapper mapper;
    public CustomerServiceImpl(CustomerRepository repository, ModelMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public CustomerDto create(CustomerDto dto) {
        var e = mapper.map(dto, Customer.class);
        e = repository.save(e);
        return mapper.map(e, CustomerDto.class);
    }

    @Override
    public CustomerDto get(Long id) {
        return repository.findById(id).map(e -> mapper.map(e, CustomerDto.class)).orElse(null);
    }

    @Override
    public List<CustomerDto> list() {
        return repository.findAll().stream().map(e -> mapper.map(e, CustomerDto.class)).collect(Collectors.toList());
    }
}
