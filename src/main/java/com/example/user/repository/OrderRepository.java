package com.example.user.repository;

import com.example.user.model.Order;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class OrderRepository {
    private final List<Order> orders = new ArrayList<>();

    public Order save(Order order) {
        orders.add(order);
        return order;
    }

    public List<Order> findAll() {
        return orders;
    }

    public List<Order> findByUserId(Long userId) {
        List<Order> result = new ArrayList<>();
        for (Order o : orders) {
            if (o.getUserId().equals(userId)) {
                result.add(o);
            }
        }
        return result;
    }
}
