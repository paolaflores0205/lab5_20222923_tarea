package com.example.lab5_20222923.repository;

import com.example.lab5_20222923.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
}
