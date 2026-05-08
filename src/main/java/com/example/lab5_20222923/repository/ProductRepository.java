package com.example.lab5_20222923.repository;

import com.example.lab5_20222923.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}
