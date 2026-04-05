package com.example.SpringBootMVC.service;

import com.example.SpringBootMVC.model.Product;
import com.example.SpringBootMVC.repository.ProductRepository;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductService3 {

    @InjectMocks
    ProductService productService;

    @Mock
    ProductRepository productRepository;

    private static Product product;

    @BeforeAll
    static void beforeAll() {
        product = Product.builder()
                .id(1)
                .name("Book")
                .price(200)
                .build();
    }

    @BeforeEach
    void beforeEach() {
        System.out.println("Before each");
    }

    @Test
    void addProductShouldAddProductSuccessfully() {

        when(productRepository.save(product)).thenReturn(product);
        Product addedProduct = productService.addProduct(product);

        assertEquals(product, addedProduct);
        System.out.println(addedProduct);

    }

    @Test
    void deleteProductShouldDeleteProductSuccessfully() {
        doNothing().when(productRepository).deleteById(1);
        productService.deleteProduct(1);
        verify(productRepository, times(1)).deleteById(1);
    }

    @Test
    void validateName() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Method validateProduct = ProductService.class.getDeclaredMethod("validateName", String.class);
        validateProduct.setAccessible(true);
        boolean book = (boolean) validateProduct.invoke(productService, "Book");
        assertTrue(book);
    }

    @Test
    void runtimeException() {
        product.setName("");

        RuntimeException runtimeException = assertThrows(RuntimeException.class, ()->{
            productService.addProduct(product);
        });

        assertEquals("Product name is invalid", runtimeException.getMessage());

    }

    @AfterEach
    void afterEach() {
        System.out.println("After Each");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("After All");
    }

}
