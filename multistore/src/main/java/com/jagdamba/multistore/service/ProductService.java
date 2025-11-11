package com.jagdamba.multistore.service;

import com.jagdamba.multistore.dto.ProductDto;
import java.util.List;

public interface ProductService {
    ProductDto create(ProductDto dto);
    ProductDto get(Long id);
    List<ProductDto> list();
}
