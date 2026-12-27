package com.basics.springai.Repository;

import java.time.LocalDate;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.basics.springai.Entity.Order;

@Component
public class OrderRepository {
    private final Map<String, Order> orderMap = Map.ofEntries(
    Map.entry("101", new Order("101", "John", "Laptop", 1, 55000.00, "PLACED",
            LocalDate.of(2026, 12, 20), LocalDate.of(2026, 12, 18))),

    Map.entry("102", new Order("102", "David", "Mobile", 2, 50000.00, "SHIPPED",
            null, LocalDate.of(2026, 12, 22))),

    Map.entry("103", new Order("103", "Smith", "Headphones", 3, 6000.00, "DELIVERED",
            LocalDate.of(2026, 12, 24), LocalDate.of(2026, 12, 19))),

    Map.entry("104", new Order("104", "Alice", "Smart Watch", 1, 12000.00, "DELIVERED",
            LocalDate.of(2026, 12, 21), LocalDate.of(2026, 12, 15))),

    Map.entry("105", new Order("105", "Robert", "Keyboard", 2, 3500.00, "PLACED",
            null, LocalDate.of(2026, 12, 25))),

    Map.entry("106", new Order("106", "Priya", "Mouse", 1, 1500.00, "SHIPPED",
            null, LocalDate.of(2026, 12, 23))),

    Map.entry("107", new Order("107", "Michael", "Monitor", 1, 18000.00, "DELIVERED",
            LocalDate.of(2026, 12, 22), LocalDate.of(2026, 12, 16))),

    Map.entry("108", new Order("108", "Emma", "Tablet", 1, 25000.00, "CANCELLED",
            null, LocalDate.of(2026, 12, 20))),

    Map.entry("109", new Order("109", "James", "Bluetooth Speaker", 2, 4500.00, "DELIVERED",
            LocalDate.of(2026, 12, 23), LocalDate.of(2026, 12, 18))),

    Map.entry("110", new Order("110", "Sophia", "Printer", 1, 9500.00, "SHIPPED",
            null, LocalDate.of(2026, 12, 24))),

    Map.entry("111", new Order("111", "Arun", "Gaming Mouse", 1, 2800.00, "DELIVERED",
            LocalDate.of(2026, 12, 25), LocalDate.of(2026, 12, 20))),

    Map.entry("112", new Order("112", "Emma", "Power Bank", 3, 3000.00, "PLACED",
            null, LocalDate.of(2026, 12, 26))),

    Map.entry("113", new Order("113", "Karthik", "External Hard Drive", 1, 6500.00, "DELIVERED",
            LocalDate.of(2026, 12, 26), LocalDate.of(2026, 12, 21))),

    Map.entry("114", new Order("114", "Olivia", "Webcam", 2, 7000.00, "SHIPPED",
            null, LocalDate.of(2026, 12, 25))),

    Map.entry("115", new Order("115", "Rahul", "Smart TV", 1, 42000.00, "DELIVERED",
            LocalDate.of(2026, 12, 26), LocalDate.of(2026, 12, 17))),

    Map.entry("116", new Order("116", "Sneha", "Refrigerator", 1, 32000.00, "DELIVERED",
            LocalDate.of(2026, 12, 20), LocalDate.of(2026, 12, 12))),

    Map.entry("117", new Order("117", "Vikram", "Washing Machine", 1, 28000.00, "SHIPPED",
            null, LocalDate.of(2026, 12, 23))),

    Map.entry("118", new Order("118", "Meera", "Air Conditioner", 1, 38000.00, "DELIVERED",
            LocalDate.of(2026, 12, 18), LocalDate.of(2026, 12, 10))),

    Map.entry("119", new Order("119", "Ravi", "Microwave Oven", 1, 11000.00, "PLACED",
            null, LocalDate.of(2026, 12, 26))),

    Map.entry("120", new Order("120", "Ananya", "Digital Camera", 1, 45000.00, "DELIVERED",
            LocalDate.of(2026, 12, 25), LocalDate.of(2026, 12, 15)))
);

    public Order getOrderById(String orderId) {
        return orderMap.get(orderId);
    }

}
