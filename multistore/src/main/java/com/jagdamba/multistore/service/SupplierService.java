package com.jagdamba.multistore.service;

import com.jagdamba.multistore.dto.SupplierDto;
import java.util.List;

public interface SupplierService {
    SupplierDto create(SupplierDto dto);
    SupplierDto get(Long id);
    List<SupplierDto> list();
}
