package com.jagdamba.multistore.service;

import com.jagdamba.multistore.dto.InvoiceDto;
import java.util.List;

public interface InvoiceService {
    InvoiceDto create(InvoiceDto dto);
    InvoiceDto get(Long id);
    List<InvoiceDto> list();
}
