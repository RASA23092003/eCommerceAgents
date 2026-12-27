package com.basics.springai.pipeline;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

import com.basics.springai.pipeline.pipelineDTO.ReturnRequest;

@Component
public class IntakeAgent {
    private static final Logger logger = LoggerFactory.getLogger(IntakeAgent.class);
    final String INSTRUCTION = """
            Read the return request sent to an online shop.
            Extract the order ID (like 101), the item, and the reason for return.
            If the customer didn't give the order ID, set orderId to null.
            Never invent an order ID.
            """;

    private final ChatClient chatClient;

    public IntakeAgent(ChatClient.Builder chatClient) {
        this.chatClient = chatClient.defaultSystem(INSTRUCTION).build();
    }

    public ReturnRequest intakeReturnRequest(String message) {
        ReturnRequest result = chatClient
                .prompt()
                .user(message)
                .call()
                .entity(ReturnRequest.class);
        logger.info("[IntakeAgent] Extracted return request: {}", result);
        return result;
    }
}
