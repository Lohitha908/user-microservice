package com.exapmple.user.repository;

import com.example.user.model.Order;
import com.example.user.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderRepositoryTest {

    private OrderRepository orderRepository;

    @BeforeEach
    void setUp() {
        orderRepository = new OrderRepository();
    }

    @Test
    void testSaveOrder() {
        Order order = new Order(1L, 101L, 201L, 2);
        Order savedOrder = orderRepository.save(order);

        assertEquals(order, savedOrder);
        assertEquals(1, orderRepository.findAll().size());
    }

    @Test
    void testFindAllOrders() {
        orderRepository.save(new Order(1L, 101L, 201L, 2));
        orderRepository.save(new Order(2L, 102L, 202L, 1));

        List<Order> allOrders = orderRepository.findAll();

        assertEquals(2, allOrders.size());
    }

    @Test
    void testFindByUserId() {
        Order o1 = new Order(1L, 101L, 201L, 2);
        Order o2 = new Order(2L, 102L, 202L, 1);
        Order o3 = new Order(3L, 101L, 203L, 3);

        orderRepository.save(o1);
        orderRepository.save(o2);
        orderRepository.save(o3);

        List<Order> user101Orders = orderRepository.findByUserId(101L);

        assertEquals(2, user101Orders.size());
        assertTrue(user101Orders.contains(o1));
        assertTrue(user101Orders.contains(o3));
    }
}
