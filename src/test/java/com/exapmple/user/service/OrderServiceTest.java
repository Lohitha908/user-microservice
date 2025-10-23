package com.exapmple.user.service;

import com.example.user.model.Order;
import com.example.user.repository.OrderRepository;
import com.example.user.service.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OrderServiceTest {

    private OrderRepository orderRepository;
    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderRepository = mock(OrderRepository.class);
        orderService = new OrderService(orderRepository);
    }

    @Test
    void testCreateOrder() {
        Order order = new Order(null, 1L, 100L, 2); // Using productId here
        Order savedOrder = new Order(1L, 1L, 100L, 2);

        when(orderRepository.save(any(Order.class))).thenReturn(savedOrder);

        Order result = orderService.createOrder(order);

        assertNotNull(result);
        assertEquals(100L, result.getProductId());
        assertEquals(1L, result.getUserId());
        assertEquals(2, result.getQuantity());

        verify(orderRepository, times(1)).save(any(Order.class));
    }

    @Test
    void testGetAllOrders() {
        List<Order> orders = Arrays.asList(
                new Order(1L, 1L, 101L, 5),
                new Order(2L, 2L, 102L, 1)
        );

        when(orderRepository.findAll()).thenReturn(orders);

        List<Order> result = orderService.getAllOrders();

        assertEquals(2, result.size());
        verify(orderRepository, times(1)).findAll();
    }

    @Test
    void testGetOrdersByUserId() {
        List<Order> userOrders = Arrays.asList(
                new Order(1L, 5L, 103L, 1),
                new Order(2L, 5L, 104L, 1)
        );

        when(orderRepository.findByUserId(5L)).thenReturn(userOrders);

        List<Order> result = orderService.getOrdersByUserId(5L);

        assertEquals(2, result.size());
        assertEquals(103L, result.get(0).getProductId());
        verify(orderRepository, times(1)).findByUserId(5L);
    }
}
