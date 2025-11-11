package com.jagdamba.multistore.service;

import com.jagdamba.multistore.dto.RawMaterialDto;
import java.util.List;

public interface RawMaterialService {
    RawMaterialDto create(RawMaterialDto dto);
    RawMaterialDto get(Long id);
    List<RawMaterialDto> list();
}
