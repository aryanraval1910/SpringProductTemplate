package com.example.SpringBootMVC.repository;

import com.example.SpringBootMVC.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}