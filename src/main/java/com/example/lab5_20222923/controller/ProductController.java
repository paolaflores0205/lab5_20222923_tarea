package com.example.lab5_20222923.controller;
import com.example.lab5_20222923.entity.Customer;
import com.example.lab5_20222923.entity.Product;
import com.example.lab5_20222923.repository.CustomerRepository;
import com.example.lab5_20222923.repository.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/product")
public class ProductController {
    final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("/lista")
    public String listar(Model model) {
        List<Product> listaProduct = productRepository.findAll();

        model.addAttribute("listaProduct", listaProduct);

        return "product/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model, @ModelAttribute("product") Product product) {
//        model.addAttribute("listaDepartaments", departmentRepository.findAll());
//        model.addAttribute("listaManagers", employeeRepository.findAll());
//        model.addAttribute("listaJobs", jobRepository.findAll());
        return "product/editFrm";
    }

    @PostMapping("/guardar")
    public String guardar(RedirectAttributes attr, Model model,
                          @ModelAttribute("product") @Valid Product product, BindingResult bindingResult) {
        if (!bindingResult.hasErrors()) { //si no hay errores, se realiza el flujo normal

            if (product.getId() == 0) {
                attr.addFlashAttribute("msg", "Producto creado exitosamente");
            } else {
                attr.addFlashAttribute("msg", "Producto actualizado exitosamente");
            }
//            employee.setHireDate(new Date()); //le agrego esto porque el hire_date era necesario (not null)
            productRepository.save(product);
            return "redirect:/product/lista";

        } else { //hay al menos 1 error
//            model.addAttribute("listaDepartaments", departmentRepository.findAll());
//            model.addAttribute("listaManagers", employeeRepository.findAll());
//            model.addAttribute("listaJobs", jobRepository.findAll());
            return "product/editFrm";
        }
    }

    @GetMapping("/editar")
    public String editar(@ModelAttribute("product") Product product,
                         Model model, @RequestParam("id") int id) {

        Optional<Product> optProduct = productRepository.findById(id);

        if (optProduct.isPresent()) {
            product = optProduct.get();
            model.addAttribute("product", product);

            return "product/editFrm";
        } else {
            return "redirect:/product/lista";
        }
    }

    @GetMapping("/borrar")
    public String borrar(@RequestParam("id") int id,
                                      RedirectAttributes attr) {

        Optional<Product> optProduct = productRepository.findById(id);

        if (optProduct.isPresent()) {
            productRepository.deleteById(id);
            attr.addFlashAttribute("msg", "Producto borrado exitosamente");
        }
        return "redirect:/product/lista";

    }

}
