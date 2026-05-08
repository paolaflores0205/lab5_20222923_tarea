package com.example.lab5_20222923.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@Getter
@Setter
@Entity
@Table(name = "invoice")
public class Invoice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable=false)
    private Integer id;

    @NotBlank(message = "El tipo es obligatorio")
    @Column(name = "type",  length = 10)
    private String type;

    @NotNull(message = "La fecha es obligatoria")
    @Column(name = "date",  length = 11)
    private LocalDate date;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    @NotNull(message = "Debe seleccionar un cliente")
    private Customer customer;


}
