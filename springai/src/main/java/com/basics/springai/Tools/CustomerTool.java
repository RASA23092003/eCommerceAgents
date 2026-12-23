package com.basics.springai.Tools;

import java.util.Optional;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import com.basics.springai.Entity.Customer;
import com.basics.springai.Repository.CustomerRepository;

@Component
public class CustomerTool {
   private final CustomerRepository customerRepository;

    public CustomerTool(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Tool(description = "Looks up a customer using their unique customerId and returns the name,email and VIP or not. For example, use customerId C101 to retrieve the customer.")
    public String customerLookUpTool(@ToolParam( description = "The customerId of the customer to look up") String customerId) {
        // Simulate looking up a customer by their ID
        Optional<Customer> customerOpt = customerRepository.getCustomerById(customerId);
        return customerOpt.map(customer -> String.format(
                    "Customer %s: %s, %s, %s",
                    customer.getId(),
                    customer.getName(),
                    customer.getEmail(),
                    customer.isVip() ? "VIP" : "Regular customer"))
        .orElse("Customer not found with Id: " + customerId);
    }

}
