package com.example.lab5_20222923.controller;

import com.example.lab5_20222923.entity.Customer;
import com.example.lab5_20222923.entity.Invoice;
import com.example.lab5_20222923.entity.InvoiceDetail;
import com.example.lab5_20222923.entity.Product;
import com.example.lab5_20222923.repository.CustomerRepository;
import com.example.lab5_20222923.repository.InvoiceDetailRepository;
import com.example.lab5_20222923.repository.InvoiceRepository;
import com.example.lab5_20222923.repository.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
@Controller
@RequestMapping("/invoice")
public class InvoiceController {

    final InvoiceRepository invoiceRepository;
    final InvoiceDetailRepository invoiceDetailRepository;
    final CustomerRepository customerRepository;
    final ProductRepository productRepository;

    public InvoiceController(InvoiceRepository invoiceRepository, InvoiceDetailRepository invoiceDetailRepository,
                             CustomerRepository customerRepository, ProductRepository productRepository) {
        this.invoiceRepository = invoiceRepository;
        this.invoiceDetailRepository = invoiceDetailRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
    }

    @GetMapping("/lista")
    public String listar(Model model) {
        List<Invoice> listaInvoice = invoiceRepository.findAll();
        List<Object[]> listaConTotales = new ArrayList<>();
        
        for (Invoice invoice : listaInvoice) {
            List<InvoiceDetail> detalles = invoiceDetailRepository.findByInvoice(invoice);
            Double total = 0.0;
            for (InvoiceDetail detalle : detalles) {
                total += detalle.getSubtotal();
            }
            listaConTotales.add(new Object[]{invoice, total});
        }

        model.addAttribute("listaInvoice", listaConTotales);

        return "invoice/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model, @ModelAttribute("invoice") Invoice invoice) {
        model.addAttribute("listaCustomer", customerRepository.findAll());
        model.addAttribute("listaProduct", productRepository.findAll());

        return "invoice/editFrm";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("invoice") @Valid Invoice invoice, BindingResult bindingResult,
                          @RequestParam(value = "productIds", required = false) List<Integer> productIds,
                          @RequestParam(value = "cantidades", required = false) List<Integer> cantidades,
                          Model model, RedirectAttributes attr) {

        if (invoice.getDate() != null && invoice.getDate().isAfter(LocalDate.now())) {
            bindingResult.rejectValue("date", "error.date", "Fecha no puede ser futura");
        }
        if (invoice.getCustomer() != null && invoice.getType() != null) {
            String tipoDoc = invoice.getCustomer().getDocumentType();
            if (invoice.getType().equals("Factura") && !tipoDoc.equals("RUC")) {
                bindingResult.rejectValue("type", "error.type", "Factura solo permite clientes con RUC");
            } else if (invoice.getType().equals("Boleta") && !tipoDoc.equals("DNI")) {
                bindingResult.rejectValue("type", "error.type", "Boleta solo permite clientes con DNI");
            }
        }
        boolean tieneProductos = false;
        if (cantidades != null) {
            for (Integer c : cantidades) {
                if (c != null && c > 0) { tieneProductos = true; break; }
            }
        }
        if (!tieneProductos) {
            model.addAttribute("msgError", "El comprobante debe tener al menos un producto");
        }

        if (bindingResult.hasErrors() || !tieneProductos) {
            model.addAttribute("listaCustomer", customerRepository.findAll());
            model.addAttribute("listaProduct", productRepository.findAll());
            return "invoice/editFrm";
        }


        for (int i = 0; i < productIds.size(); i++) {
            if (cantidades.get(i) > 0) {
                Product p = productRepository.findById(productIds.get(i)).get();
                if (cantidades.get(i) > p.getStock()) {
                    model.addAttribute("msgError", "Stock insuficiente para: " + p.getName());
                    model.addAttribute("listaCustomer", customerRepository.findAll());
                    model.addAttribute("listaProduct", productRepository.findAll());
                    return "invoice/editFrm";
                }
            }
        }



        Invoice facturaGuardada = invoiceRepository.save(invoice);
        for (int i = 0; i < productIds.size(); i++) {
            if (cantidades.get(i) > 0) {
                Product p = productRepository.findById(productIds.get(i)).get();

                InvoiceDetail det = new InvoiceDetail();
                det.setInvoice(facturaGuardada);
                det.setProduct(p);
                det.setQuantity(cantidades.get(i));
                det.setPrice(p.getPrice());
                det.setSubtotal(p.getPrice() * cantidades.get(i)); // Cálculo obligatorio [cite: 105]
                invoiceDetailRepository.save(det);
                p.setStock(p.getStock() - cantidades.get(i));
                productRepository.save(p);
            }
        }



        attr.addFlashAttribute("msg", "Comprobante creado exitosamente");
        return "redirect:/invoice/lista";

    }


}
