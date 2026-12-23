package com.basics.springai.Repository;

import java.util.Map;

import org.springframework.stereotype.Component;

import com.basics.springai.Entity.Order;

@Component
public class OrderRepository {
    private final Map<String, Order> orderMap = Map.ofEntries(
        Map.entry("101", new Order("101", "John", "Laptop", 1, 55000, "PLACED")),
        Map.entry("102", new Order("102", "David", "Mobile", 2, 50000, "SHIPPED")),
        Map.entry("103", new Order("103", "Smith", "Headphones", 3, 6000, "DELIVERED"))
    );

    public Order getOrderById(String orderId) {
        return orderMap.get(orderId);
    }

}
