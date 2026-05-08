package com.example.lab5_20222923.entity;
import jakarta.persistence.*;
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

    @Column(name = "type",  length = 10)
    private String type;

    @Column(name = "date",  length = 11)
    private Date date;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;
}
