package com.jagdamba.multistore.service;

import com.jagdamba.multistore.dto.OrderDto;
import java.util.List;

public interface OrderService {
    OrderDto create(OrderDto dto);
    OrderDto get(Long id);
    List<OrderDto> list();
}
