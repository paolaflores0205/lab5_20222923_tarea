package com.example.lab5_20222923.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.MappingException;
import org.hibernate.validator.constraints.UniqueElements;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "product")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable=false)
    private int id;

    @UniqueElements(message = "Ya existe ese nombre")
    @NotBlank(message = "El campo no puede estar vacío")
    @Column(name = "name",  length = 100)
    private String name;

    @Positive(message = "Precio mayor a 0")
    @NotBlank(message = "El campo no puede estar vacío")
    @Column(name = "price")
    private Double price;

    @PositiveOrZero(message = "Stock mayor o igual cero")
    @Column(name = "stock")
    private Integer stock;
}
