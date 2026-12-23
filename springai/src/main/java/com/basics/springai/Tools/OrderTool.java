package com.basics.springai.Tools;

import java.util.Optional;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import com.basics.springai.Entity.Order;
import com.basics.springai.Repository.OrderRepository;

@Component
public class OrderTool {
    private final OrderRepository orderRepository;

    public OrderTool(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Tool(description = "Looks up an order using its unique orderId and returns the corresponding order details. For example, use orderId 101 to retrieve the order.")
    public String orderLookUpTool(@ToolParam(description = "The orderId of the order to look up") String orderId) {
        // Simulate looking up an order by its ID
        Optional<Order> orderOpt = Optional.ofNullable(orderRepository.getOrderById(orderId));
        return orderOpt.map(order -> String.format(
                    "Order %s: %s, %s, Quantity: %d, Price: %.2f, Status: %s",
                    order.getOrderId(),
                    order.getCustomerName(),
                    order.getProductName(),
                    order.getQuantity(),
                    order.getTotalAmount(),
                    order.getOrderStatus()))
                .orElse("Order not found with Id: " + orderId);
    }
}
