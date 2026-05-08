package com.example.lab5_20222923.dto;

import com.example.lab5_20222923.entity.Invoice;

public interface InvoiceDto {
    Invoice getInvoice();
    Double getTotal();
}
