package com.jagdamba.multistore.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.modelmapper.ModelMapper;
import java.util.List;
import java.util.stream.Collectors;

import com.jagdamba.multistore.repository.InvoiceRepository;
import com.jagdamba.multistore.entity.Invoice;
import com.jagdamba.multistore.dto.InvoiceDto;
import com.jagdamba.multistore.service.InvoiceService;

@Service
public class InvoiceServiceImpl implements InvoiceService {
    private final InvoiceRepository repository;
    private final ModelMapper mapper;
    public InvoiceServiceImpl(InvoiceRepository repository, ModelMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }
    @Override
    public InvoiceDto create(InvoiceDto dto) {
        var e = mapper.map(dto, Invoice.class);
        e = repository.save(e);
        return mapper.map(e, InvoiceDto.class);
    }

    @Override
    public InvoiceDto get(Long id) {
        return repository.findById(id).map(e -> mapper.map(e, InvoiceDto.class)).orElse(null);
    }

    @Override
    public List<InvoiceDto> list() {
        return repository.findAll().stream().map(e -> mapper.map(e, InvoiceDto.class)).collect(Collectors.toList());
    }
}
