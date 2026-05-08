package com.example.lab5_20222923.controller;
import com.example.lab5_20222923.entity.Customer;
import com.example.lab5_20222923.repository.CustomerRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/customer")
public class CustomerController {

    final CustomerRepository customerRepository;

    public CustomerController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @GetMapping("/lista")
    public String listar(Model model) {
        List<Customer> listaCustomer = customerRepository.findAll();

        model.addAttribute("listaCustomer", listaCustomer);

        return "customer/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model, @ModelAttribute("customer") Customer customer) {
//        model.addAttribute("listaDepartaments", departmentRepository.findAll());
//        model.addAttribute("listaManagers", employeeRepository.findAll());
//        model.addAttribute("listaJobs", jobRepository.findAll());
        return "customer/editFrm";
    }

    @PostMapping("/guardar")
    public String guardar(RedirectAttributes attr, Model model,
                                  @ModelAttribute("customer") @Valid Customer customer, BindingResult bindingResult) {

        if ((customer.getDocument()!=null) && (!customer.getDocument().isEmpty())) {
            if ("DNI".equals(customer.getDocumentType()) && customer.getDocument().length() != 8) {
                bindingResult.rejectValue("document", "error.document", "El DNI debe tener exactamente 8 dígitos numéricos");
            }
            else if ("RUC".equals(customer.getDocumentType()) && customer.getDocument().length() != 11) {
                bindingResult.rejectValue("document", "error.document", "El RUC debe tener exactamente 11 dígitos numéricos");
            }
        }

        Customer c = customerRepository.findByDocument(customer.getDocument());
        if (c != null && c.getId() != customer.getId()) {
            bindingResult.rejectValue("document", "error.document", "Documento debe ser único");
        }

        if (!bindingResult.hasErrors()) { //si no hay errores, se realiza el flujo normal

            if (customer.getId() == 0) {
                attr.addFlashAttribute("msg", "Cliente creado exitosamente");
            } else {
                attr.addFlashAttribute("msg", "Cliente actualizado exitosamente");
            }
//            employee.setHireDate(new Date()); //le agrego esto porque el hire_date era necesario (not null)
            customerRepository.save(customer);
            return "redirect:/customer/lista";

        } else { //hay al menos 1 error
//            model.addAttribute("listaDepartaments", departmentRepository.findAll());
//            model.addAttribute("listaManagers", employeeRepository.findAll());
//            model.addAttribute("listaJobs", jobRepository.findAll());
            return "customer/editFrm";
        }
    }

    @GetMapping("/editar")
    public String editar(@ModelAttribute("customer") Customer customer,
                                 Model model, @RequestParam("id") int id) {

        Optional<Customer> optProduct = customerRepository.findById(id);

        if (optProduct.isPresent()) {
            customer = optProduct.get();
            model.addAttribute("customer", customer);

            return "customer/editFrm";
        } else {
            return "redirect:/customer/lista";
        }
    }

    @GetMapping("/borrar")
    public String borrarTransportista(@RequestParam("id") int id,
                                      RedirectAttributes attr) {

        Optional<Customer> optProduct = customerRepository.findById(id);

        if (optProduct.isPresent()) {
            customerRepository.deleteById(id);
            attr.addFlashAttribute("msg", "Cliente borrado exitosamente");
        }
        return "redirect:/customer/lista";

    }

}
