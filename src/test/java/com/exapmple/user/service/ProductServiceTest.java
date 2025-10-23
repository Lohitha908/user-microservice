package com.exapmple.user.service;

import com.example.user.model.Product;
import com.example.user.repository.ProductRepository;
import com.example.user.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProductServiceTest {

    private ProductRepository productRepository;
    private ProductService productService;

    @BeforeEach
    void setUp() {
        productRepository = mock(ProductRepository.class);
        productService = new ProductService(productRepository);
    }

    @Test
    void testCreateProduct() {
        Product product = new Product(null, "Keyboard", 55.0);
        Product savedProduct = new Product(1L, "Keyboard", 55.0);

        when(productRepository.save(any(Product.class))).thenReturn(savedProduct);

        Product result = productService.createProduct(product);

        assertNotNull(result);
        assertEquals("Keyboard", result.getName());
        assertEquals(55.0, result.getPrice());
        verify(productRepository, times(1)).save(any(Product.class));
    }

    @Test
    void testGetAllProducts() {
        List<Product> products = Arrays.asList(
                new Product(1L, "Mouse", 25.0),
                new Product(2L, "Monitor", 150.0)
        );

        when(productRepository.findAll()).thenReturn(products);

        List<Product> result = productService.getAllProducts();

        assertEquals(2, result.size());
        verify(productRepository, times(1)).findAll();
    }

    @Test
    void testGetProductById() {
        Product product = new Product(1L, "Headphones", 75.0);
        when(productRepository.findById(1L)).thenReturn(product);

        Product result = productService.getProductById(1L);

        assertNotNull(result);
        assertEquals("Headphones", result.getName());
        verify(productRepository, times(1)).findById(1L);
    }
}
