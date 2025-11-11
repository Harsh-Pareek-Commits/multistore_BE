package com.jagdamba.multistore.service;

import com.jagdamba.multistore.dto.StockDto;
import java.util.List;

public interface StockService {
    StockDto create(StockDto dto);
    StockDto get(Long id);
    List<StockDto> list();
}
