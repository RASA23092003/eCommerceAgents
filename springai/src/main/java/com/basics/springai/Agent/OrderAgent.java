package com.basics.springai.Agent;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

import com.basics.springai.Tools.OrderTool;

@Component
public class OrderAgent {

    private static final Logger log = LoggerFactory.getLogger(OrderAgent.class);
    private final OrderTool orderTool;
    private final ChatClient chatClient;
    private final String INSTRUCTION="""
            Always use the orderLookup tool to retrieve order details whenever a customer asks about an order.
            Never guess, assume, or make up order information, shipping status, or delivery dates.
            If the customer asks about an order but does not provide an Order ID, politely ask them to share their Order ID.
            Once the customer provides an Order ID, call the orderLookup tool with that ID.
            Use only the information returned by the tool to answer order-related questions.
            If the order ID is not found, politely inform the customer that no order was found with that ID.
            If the customer asks questions unrelated to orders, politely explain that you can only assist with order-related queries.
            Never provide information about another customer's order.
            Do not claim that an order is shipped, delivered, cancelled, or delayed unless confirmed by the tool.
                """;
    
    public OrderAgent(OrderTool orderTool, ChatClient.Builder chatClient) {
        this.orderTool = orderTool;
        this.chatClient = chatClient.defaultSystem(INSTRUCTION).build();
    }

    public String handleOrderQuery(String customerQuery) {
        log.info("[OrderAgent] Processing customer query: {}", customerQuery);
        return chatClient.prompt()
                .user(customerQuery)
                .tools(orderTool)
                .call()
                .content();
    }
    
}
