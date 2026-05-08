package com.example.lab5_20222923.repository;

import com.example.lab5_20222923.entity.InvoiceDetail;
import com.example.lab5_20222923.entity.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InvoiceDetailRepository extends JpaRepository<InvoiceDetail, Integer> {
    List<InvoiceDetail> findByInvoice(Invoice invoice);
}
