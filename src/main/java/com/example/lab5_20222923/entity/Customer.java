package com.example.lab5_20222923.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "customer")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable=false)
    private int id;


    @NotBlank(message = "El campo no puede estar vacío")
    @Column(name = "name",  length = 100)
    private String name;


    @Size(min=8,max = 11, message = "Debe tener entre 8 y 11 dígitos numéricos")
    @NotBlank(message = "El campo no puede estar vacío")
    @Column(name = "document")
    private String document;


    @NotBlank(message = "El campo no puede estar vacío")
    @Column(name = "document_type",  length = 10)
    private String documentType;


}
