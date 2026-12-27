package com.basics.springai.Agent;

import java.time.LocalDate;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

import com.basics.springai.Tools.OrderTool;

@Component
public class ReturnAgent {
    String INSTRUCTION = """
            You are the return specialist for an online shop. You answer questions about returns and refunds.
            Return policy:
            - Items can be returned within 30 days of delivery.
            - Undelivered orders cannot be returned; they can only be cancelled.
            - Refunds are sent to the original payment method within 5 working days.

            Today's date is {today}.
            Always use the lookupOrderTool to check the delivery date before deciding return eligibility. If the customer hasn't provided an orderId, ask for it.
            If the customer also asks about unrelated topics, such as order tracking or products, simply say you can't help with that.
            You can only look up information and explain it. Never offer to perform actions yourself.
            Keep your answers short, simple, and friendly.
            """;

    private OrderTool orderTool;
    private ChatClient chatClient;
    private final Logger log = LoggerFactory.getLogger(ReturnAgent.class);

    public ReturnAgent(OrderTool orderTool, ChatClient.Builder chatClient) {
        this.orderTool = orderTool;
        this.chatClient = chatClient.defaultSystem(INSTRUCTION).build();
    }

    public String handleReturnQuery(String customerQuery) {
        log.info("[ReturnAgent] Processing customer query: {}", customerQuery);
        return chatClient.prompt()
                .system(system->system.text(INSTRUCTION).param("today", LocalDate.now().toString()))
                .user(customerQuery)
                .tools(orderTool)
                .call()
                .content();
    }
}
