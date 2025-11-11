package com.jagdamba.multistore.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.modelmapper.ModelMapper;
import java.util.List;
import java.util.stream.Collectors;

import com.jagdamba.multistore.repository.UserRepository;
import com.jagdamba.multistore.entity.User;
import com.jagdamba.multistore.dto.UserDto;
import com.jagdamba.multistore.service.UserService;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository repository;
    private final ModelMapper mapper;
    public UserServiceImpl(UserRepository repository, ModelMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public UserDto create(UserDto dto) {
        var e = mapper.map(dto, User.class);
        e = repository.save(e);
        return mapper.map(e, UserDto.class);
    }

    @Override
    public UserDto get(Long id) {
        return repository.findById(id).map(e -> mapper.map(e, UserDto.class)).orElse(null);
    }

    @Override
    public List<UserDto> list() {
        return repository.findAll().stream().map(e -> mapper.map(e, UserDto.class)).collect(Collectors.toList());
    }
}
