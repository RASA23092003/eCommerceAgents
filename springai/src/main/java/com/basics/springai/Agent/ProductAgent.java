package com.basics.springai.Agent;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

import com.basics.springai.Tools.ProductTool;

@Component
public class ProductAgent {

    private final String INSTRUCTION = """
            You are a product specialist for an online shop. 
            You answer customer questions about products, prices, and stock availability. 
            Always use the productTool tool to get real product details; 
            never guess or make up information. 
            For other queries, such as orders, deliveries, or returns, 
            you can only look up information and explain it. 
            Never offer to perform actions yourself. 
            Keep your answers short, simple, and friendly.""";

    private ProductTool productTool;
    private ChatClient chatClient;
    private final Logger log = LoggerFactory.getLogger(ProductAgent.class);

    public ProductAgent(ProductTool productTool, ChatClient.Builder chatClient) {
        this.productTool = productTool;
        this.chatClient = chatClient.defaultSystem(INSTRUCTION).build();
    }

    public String handleProductQuery(String customerQuery) {
        log.info("[ProductAgent] Processing customer query: {}", customerQuery);
        return chatClient.prompt()
                .user(customerQuery)
                .tools(productTool)
                .call()
                .content();
    }
}
