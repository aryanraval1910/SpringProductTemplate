package com.example.SpringInterceptors.service;

import com.example.SpringInterceptors.model.Product;
import com.example.SpringInterceptors.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public List<Product> getProducts() {
        List<Product> products = productRepository.findAll();
        return products;
    }

    public Product addProduct(Product product) {
        if(validateName(product.getName())) {
            return productRepository.save(product);
        }
        else {
            throw new RuntimeException("Product name is invalid");
        }
    }

    private boolean validateName(String name) {
        return name!=null && !name.isEmpty();
    }

    public void deleteProduct(int pid) {
        productRepository.deleteById(pid);
    }
}
