package com.basics.springai.Superviser;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import com.basics.springai.Agent.OrderAgent;
import com.basics.springai.Agent.ProductAgent;
import com.basics.springai.Agent.ReturnAgent;

@Component
public class SuperviserTools {
    private final OrderAgent orderAgent;
    private final ReturnAgent returnsAgent;
    private final ProductAgent productsAgent;

    public SuperviserTools(OrderAgent orderAgent, ReturnAgent returnsAgent, ProductAgent productsAgent) {
        this.orderAgent = orderAgent;
        this.returnsAgent = returnsAgent;
        this.productsAgent = productsAgent;
    }

    //use agents as Tools (single prompt can be answered by multiple agents)

    @Tool(description = "Ask orderAgent about order status, tracking, shipping, or delivery.")
    public String askOrder(@ToolParam(description= "the question,including any order id")String customerMessage) {
        return orderAgent.handleOrderQuery(customerMessage);
    }

    @Tool(description = "Ask productAgent about products, prices, and stock availability.")
    public String askProduct(@ToolParam(description= "the question, including any product name")String customerMessage) {
        return productsAgent.handleProductQuery(customerMessage);
    }

    @Tool(description = "Ask returnAgent about whether a product can be returned, or about refunded and cancelled.")
    public String askReturn(@ToolParam(description= "the question,including any order id")String customerMessage) {
        return returnsAgent.handleReturnQuery(customerMessage);
    }
    
}
