package com.jagdamba.multistore.service;

import com.jagdamba.multistore.dto.UserDto;
import java.util.List;

public interface UserService {
    UserDto create(UserDto dto);
    UserDto get(Long id);
    List<UserDto> list();
}
