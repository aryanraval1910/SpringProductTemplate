package com.example.SpringBootMVC.service;

import com.example.SpringBootMVC.model.Product;
import com.example.SpringBootMVC.repository.ProductRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class ProductService2 {

    @InjectMocks
    ProductService productService;

    @Mock
    ProductRepository productRepository;

    @Test
    void testMethod() {
        Product product = Product.builder()
                .id(1)
                .name("IPHONE 18")
                .price(200000)
                .build();

        Mockito.when(productRepository.save(product)).thenReturn(product);

        Product addedProduct = productService.addProduct(product);

        Assertions.assertEquals(product, addedProduct);
        System.out.println(addedProduct);
    }
}
