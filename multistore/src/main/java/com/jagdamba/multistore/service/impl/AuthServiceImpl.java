package com.jagdamba.multistore.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.modelmapper.ModelMapper;
import com.jagdamba.multistore.repository.UserRepository;
import com.jagdamba.multistore.security.JwtUtil;
import com.jagdamba.multistore.entity.User;
import com.jagdamba.multistore.dto.UserDto;
import com.jagdamba.multistore.service.AuthService;

@Service

public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final ModelMapper mapper;

	public AuthServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil,
			ModelMapper mapper) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.jwtUtil = jwtUtil;
		this.mapper = mapper;
	}

    @Override
    public String login(String username, String password) {
        var u = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("Invalid credentials"));
        if (!passwordEncoder.matches(password, u.getPasswordHash())) throw new RuntimeException("Invalid credentials");
        return jwtUtil.generateToken(u.getUsername(), u.getId(), u.getStoreId(), u.getRole());
    }

    @Override
    public void register(UserDto dto) {
        if (userRepository.findByUsername(dto.getUsername()).isPresent()) throw new RuntimeException("Username exists");
        User u = mapper.map(dto, User.class);
        u.setPasswordHash(passwordEncoder.encode(dto.getPassword()));
        userRepository.save(u);
    }
}
