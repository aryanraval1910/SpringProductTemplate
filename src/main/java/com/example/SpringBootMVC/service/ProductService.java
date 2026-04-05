package com.example.SpringBootMVC.service;

import com.example.SpringBootMVC.model.Product;
import com.example.SpringBootMVC.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getProducts() {
        List<Product> productList = Arrays.asList(new Product(1,"ONE PLUS 11R",40000.00),
                new Product(2,"Vivo Y21",20000.00),
                new Product(3,"IPHONE17",180000.00));

        return productList;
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
