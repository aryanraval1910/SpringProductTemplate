package com.example.SpringInterceptors.repository;

import com.example.SpringInterceptors.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}