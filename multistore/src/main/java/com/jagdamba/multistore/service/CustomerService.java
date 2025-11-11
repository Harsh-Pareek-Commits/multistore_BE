package com.jagdamba.multistore.service;

import com.jagdamba.multistore.dto.CustomerDto;
import java.util.List;

public interface CustomerService {
    CustomerDto create(CustomerDto dto);
    CustomerDto get(Long id);
    List<CustomerDto> list();
}
