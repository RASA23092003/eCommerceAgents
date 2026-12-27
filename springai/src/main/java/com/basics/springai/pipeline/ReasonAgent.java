package com.basics.springai.pipeline;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

import com.basics.springai.pipeline.pipelineDTO.ReasonCheck;
import com.basics.springai.pipeline.pipelineDTO.ReturnRequest;

@Component
public class ReasonAgent {
    private static final Logger logger = LoggerFactory.getLogger(IntakeAgent.class);
    final String INSTRUCTION = """
            You classify why a customer wants to return an item.
            - FAULTY: The item is broken, damaged, or not working as intended.
            - CHANGE_OF_MIND: anything else , for example it doesnt fit , The customer simply changed their mind and wants to return the item.
           Give one sentence explanation for your classification.
            """;

    private final ChatClient chatClient;

    public ReasonAgent(ChatClient.Builder chatClient) {
        this.chatClient = chatClient.defaultSystem(INSTRUCTION).build();
    }

    public ReasonCheck checkReason(ReturnRequest request) {
        ReasonCheck result = chatClient
                .prompt()
                .user("Item: " + request.item() + "\nReason: " + request.reason())
                .call()
                .entity(ReasonCheck.class);
        logger.info("[ReasonAgent] Classified reason: {}", result);
        return result;
    }
}
