package com.basics.springai.Repository;

import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.basics.springai.Entity.Customer;

@Component
public class CustomerRepository {
     private final Map<String, Customer> customerMap = Map.ofEntries(
    Map.entry("C101", new Customer("C101", "John", "john@gmail.com", true)),
    Map.entry("C102", new Customer("C102", "David", "david@gmail.com", false)),
    Map.entry("C103", new Customer("C103", "Smith", "smith@gmail.com", true)),
    Map.entry("C104", new Customer("C104", "Robert", "robert@gmail.com", false)),
    Map.entry("C105", new Customer("C105", "Alice", "alice@gmail.com", true)));

    public Optional<Customer> getCustomerById(String customerId) {
        return Optional.ofNullable(customerMap.get(customerId));
    }
}
