package com.jagdamba.multistore.service;

import com.jagdamba.multistore.dto.ProductionBatchDto;
import java.util.List;

public interface ProductionBatchService {
    ProductionBatchDto create(ProductionBatchDto dto);
    ProductionBatchDto get(Long id);
    List<ProductionBatchDto> list();
}
