package com.jagdamba.multistore.service;

import com.jagdamba.multistore.dto.UserDto;

public interface AuthService {
    String login(String username, String password);
    void register(UserDto dto);
}
