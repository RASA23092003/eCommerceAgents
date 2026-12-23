package com.basics.springai.Agent;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

import com.basics.springai.Entity.Triage;

@Component
public class TriageAgent {
    String INSTRUCTION = """
            You are a message classification assistant for an online shop. Classify each customer message into one of these categories:
            - ORDER: Order status, tracking, shipping, or delivery.
            - RETURNS: Returns, refunds, or cancellations.
            - PRODUCTS: Product details, prices, or stock availability.
            - UNKNOWN: Anything else.
            If a message covers multiple categories, choose the category that represents the customer's main request.
            Always provide the category and a one-sentence reason for your choice. Keep your response short and clear.
            """;

    private final Logger log = LoggerFactory.getLogger(TriageAgent.class);
    private final ChatClient chatClient;

    TriageAgent(ChatClient.Builder chatClient) {
        this.chatClient = chatClient.defaultSystem(INSTRUCTION).build();
    }

    public Triage classifyMessage(String customerMessage) {
        log.info("[TriageAgent] Classifying customer message: {}", customerMessage);
        Triage triage = chatClient.prompt()
                .user(customerMessage)
                .call()
                .entity(Triage.class);
        return triage;
    }
}
