package com.example.lab5_20222923.repository;

import com.example.lab5_20222923.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {
    Customer findByDocument(String document);
}