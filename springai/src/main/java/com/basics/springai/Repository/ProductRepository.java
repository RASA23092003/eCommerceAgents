package com.basics.springai.Repository;

import java.util.Map;

import org.springframework.stereotype.Component;

import com.basics.springai.Entity.Product;

@Component
public class ProductRepository {
     private final Map<String, Product> productMap = Map.ofEntries(
    Map.entry("Laptop", new Product("Laptop", 55000.00, true, 2,
            "Dell Laptop with 16GB RAM")),
    Map.entry("Mobile", new Product("Mobile", 25000.00, true, 3,
            "Samsung smartphone with 128GB storage")),
    Map.entry("Headphones", new Product("Headphones", 2000.00, true, 5,
            "Wireless Bluetooth headphones")),
    Map.entry("Keyboard", new Product("Keyboard", 1500.00, false, 2,
            "Mechanical gaming keyboard")),
    Map.entry("Mouse", new Product("Mouse", 800.00, true, 4,
            "Wireless optical mouse")));

    public Product getProductByName(String productName) {
        return productMap.get(productName);
    }
}
