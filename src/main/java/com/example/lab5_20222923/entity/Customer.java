package com.example.lab5_20222923.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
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


    @Pattern(regexp = "^[0-9]*$", message = "Debe utilizar solo números")
    @NotBlank(message = "El campo no puede estar vacío")
    @Column(name = "document")
    private String document;


    @NotBlank(message = "El campo no puede estar vacío")
    @Column(name = "document_type",  length = 10)
    private String documentType;


}
