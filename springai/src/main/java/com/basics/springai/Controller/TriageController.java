package com.basics.springai.Controller;

import org.springframework.web.bind.annotation.RestController;

import com.basics.springai.Agent.OrderAgent;
import com.basics.springai.Agent.ProductAgent;
import com.basics.springai.Agent.ReturnAgent;
import com.basics.springai.Agent.TriageAgent;
import com.basics.springai.Entity.Triage;
import com.basics.springai.dto.RouterResponse;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/router")
public class TriageController {
    
    private final TriageAgent triageAgent;
    private final OrderAgent orderAgent;
    private final ReturnAgent returnAgent;
    private final ProductAgent productAgent;

    public TriageController(TriageAgent triageAgent, OrderAgent orderAgent, ReturnAgent returnAgent, ProductAgent productAgent) {
        this.triageAgent = triageAgent;
        this.orderAgent = orderAgent;
        this.returnAgent = returnAgent;
        this.productAgent = productAgent;
    }

    @GetMapping("/ask")
    public RouterResponse ask(@RequestParam String query) {
        Triage triage = triageAgent.classifyMessage(query);
        String answer=switch (triage.getCategory()) {
            case ORDER -> orderAgent.handleOrderQuery(query);
            case RETURNS -> returnAgent.handleReturnQuery(query);
            case PRODUCTS -> productAgent.handleProductQuery(query);
            case UNKNOWN -> "I'm sorry, I can only help with Order, Returns, and Products related queries. Please provide more details.";
            default -> "I'm sorry, I didn't understand that.";
        };
        
        return new RouterResponse(answer, triage.getCategory().name(), triage.getReason());
    }
    
}
