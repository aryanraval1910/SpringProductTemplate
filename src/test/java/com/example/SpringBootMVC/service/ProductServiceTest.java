package com.example.SpringBootMVC.service;

import com.example.SpringBootMVC.model.Product;
import com.example.SpringBootMVC.repository.ProductRepository;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.function.BooleanSupplier;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {
    @Mock
    ProductRepository productRepository;

    @InjectMocks
    ProductService productService;

    private static Product product = null;

    @BeforeAll
    static void beforeAllMethod() {
        product = new Product();
        product.setId(1);
        product.setName("IPHONE");
        product.setPrice(20000);
    }

    @BeforeEach
    void beforeEachMethod() {
        System.out.println("Before Each");
    }

    @AfterEach
    void afterEachMethod() {
        System.out.println("After Each");
    }

    @AfterAll
    static void afterAllMethod() {
        System.out.println("After All");
    }

    @Test
    void insertProductShouldInsertProductSuccessfully() {

        when(productRepository.save(product)).thenReturn(product);
        Product addedProduct = productService.addProduct(product);
        assertTrue(addedProduct.getId() == 1);
        assertEquals(1, addedProduct.getId());
        System.out.println(addedProduct);
    }

    @Test
    void testPrivateMethod_validateProductName() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Method validateProductName = ProductService.class.getDeclaredMethod("validateName", String.class);
        validateProductName.setAccessible(true);
        boolean book = (boolean) validateProductName.invoke(productService, "Book");
        assertTrue(book);
    }

    @Test
    void testPrivateMethod_validateProductNameIfNameIsInvalid() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Method validateProductName = ProductService.class.getDeclaredMethod("validateName", String.class);
        validateProductName.setAccessible(true);
        boolean book = (boolean) validateProductName.invoke(productService, "");
        assertFalse(book);
    }

    @Test
    void addProductShouldThrowExceptionForInvalidProductName() {
        product.setName("");
        RuntimeException  runtimeException =assertThrows(RuntimeException.class, () -> {
            productService.addProduct(product);
        });

        assertEquals("Product name is invalid", runtimeException.getMessage());
        verify(productRepository, times(0)).save(any(Product.class));
    }

    @Test
    void deleteProductShouldDeleteProductSuccessfully() {
        doNothing().when(productRepository).deleteById(1);
        productService.deleteProduct(1);
        // how can we assert
        verify(productRepository, times(1)).deleteById(1);
    }

}