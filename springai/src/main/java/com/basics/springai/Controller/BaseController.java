package com.basics.springai.Controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.RestController;

import com.basics.springai.Agent.OrderAgent;
import com.basics.springai.Tools.OrderTool;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class BaseController {
    private final ChatClient chatClient;

    private final OrderTool orderTool;
    private final OrderAgent orderAgent;

    public BaseController(ChatClient.Builder chatClient,OrderTool orderTool, OrderAgent orderAgent) {
        this.chatClient = chatClient.build();
        this.orderTool = orderTool;
        this.orderAgent = orderAgent;
    }

    @GetMapping("/api/chat")
    public String chat(@RequestParam String prompt) {
        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }

    @GetMapping("/api/checkOrder")
    public String checkOrder(@RequestParam String prompt) {
         return chatClient.prompt()
                .system("You help customers with Orders,use tools to look up order details based on orderId, and provide relevant information.Never Guess")
                .user(prompt)
                .tools(orderTool)
                .call()
                .content();
    }

    @GetMapping("/api/query")
    public String orderAgent(@RequestParam String param) {
        return orderAgent.handleCustomerQuery(param);
    }
    
    
    
}
