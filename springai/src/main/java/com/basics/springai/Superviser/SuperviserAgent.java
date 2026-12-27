package com.basics.springai.Superviser;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

@Component
public class SuperviserAgent {
    private final String DESCRIPTION = """
            You are the support supervisor for an online shoe store.
            You do not know any order, product, or policy details yourself.
            Ask the right specialist for each part of the customer message.
            If the message has several questions, ask each specialist that is necessary.
            Then write one short, friendly reply that combines their answers.
            If no specialist agent fits, say you can only help with order, return, and product details.
            """;

    private final ChatClient chatClient;
    private final SuperviserTools superviserTools;
    private final Logger log = LoggerFactory.getLogger(SuperviserAgent.class);

    public SuperviserAgent(ChatClient.Builder chatClient, SuperviserTools superviserTools) {
        this.chatClient = chatClient.defaultSystem(DESCRIPTION).build();
        this.superviserTools = superviserTools;
    }

    public String handleCustomerMessage(String customerMessage) {
        log.info("[SuperviserAgent] Processing customer message: {}", customerMessage);
        return chatClient.prompt()
                .user(customerMessage)
                .tools(superviserTools)
                .call()
                .content();
    }
}
