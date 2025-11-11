package com.jagdamba.multistore.service;

import com.jagdamba.multistore.dto.StoreDto;
import java.util.List;

public interface StoreService {
    StoreDto create(StoreDto dto);
    StoreDto get(Long id);
    List<StoreDto> list();
}
