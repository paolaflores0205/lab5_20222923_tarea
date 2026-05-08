package com.example.lab5_20222923.repository;
import com.example.lab5_20222923.dto.InvoiceDto;
import com.example.lab5_20222923.entity.Customer;
import com.example.lab5_20222923.entity.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, Integer>{
    @Query(nativeQuery = true, value = "select i.*, sum(id.subtotal) " +
            "from invoice i " +
            "join invoice_detail id on i.id = id.invoice_id group by i.id")
    List<InvoiceDto> findAllWithTotal();
}
