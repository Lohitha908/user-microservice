package com.exapmple.user.repository;

import com.example.user.model.Product;
import com.example.user.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProductRepositoryTest {

    private ProductRepository productRepository;

    @BeforeEach
    void setUp() {
        productRepository = new ProductRepository();
    }

    @Test
    void testSaveProduct() {
        Product product = new Product(1L, "Widget", 9.99);
        Product savedProduct = productRepository.save(product);

        assertEquals(product, savedProduct);
        assertEquals(1, productRepository.findAll().size());
    }

    @Test
    void testFindAllProducts() {
        Product p1 = new Product(1L, "Widget", 9.99);
        Product p2 = new Product(2L, "Gadget", 19.99);

        productRepository.save(p1);
        productRepository.save(p2);

        List<Product> products = productRepository.findAll();

        assertEquals(2, products.size());
        assertTrue(products.contains(p1));
        assertTrue(products.contains(p2));
    }

    @Test
    void testFindById() {
        Product p1 = new Product(1L, "Widget", 9.99);
        Product p2 = new Product(2L, "Gadget", 19.99);

        productRepository.save(p1);
        productRepository.save(p2);

        Product found = productRepository.findById(2L);

        assertNotNull(found);
        assertEquals("Gadget", found.getName());
    }

    @Test
    void testFindById_NotFound() {
        Product p = new Product(1L, "Widget", 9.99);
        productRepository.save(p);

        Product found = productRepository.findById(99L);

        assertNull(found);
    }
}
