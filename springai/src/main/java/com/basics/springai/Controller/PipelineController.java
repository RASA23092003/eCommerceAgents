package com.basics.springai.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.basics.springai.Entity.Order;
import com.basics.springai.Repository.OrderRepository;
import com.basics.springai.pipeline.IntakeAgent;
import com.basics.springai.pipeline.ReasonAgent;
import com.basics.springai.pipeline.ReturnRules;
import com.basics.springai.pipeline.pipelineDTO.CustomerReplay;
import com.basics.springai.pipeline.pipelineDTO.EligibilityDecision;
import com.basics.springai.pipeline.pipelineDTO.PipelineResult;
import com.basics.springai.pipeline.pipelineDTO.ReasonCheck;
import com.basics.springai.pipeline.pipelineDTO.ReturnRequest;

import java.util.Optional;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/pipeline")
public class PipelineController {
    
    private final IntakeAgent intakeAgent;
    private final OrderRepository orderRepository;
    private final ReasonAgent reasonAgent;
    private final ReturnRules returnRules;  
   

    public PipelineController(IntakeAgent intakeAgent, OrderRepository orderRepository, ReasonAgent reasonAgent, ReturnRules returnRules) { {
        this.intakeAgent = intakeAgent;
        this.orderRepository = orderRepository;
        this.reasonAgent = reasonAgent;
        this.returnRules = returnRules;
    }
    }


    @GetMapping("/return")
    public PipelineResult processReturn(@RequestParam String message) {
        ReturnRequest request = intakeAgent.intakeReturnRequest(message);
        if(request.orderId()==null || request.orderId().isBlank()){
            CustomerReplay askforId = new CustomerReplay("we need your Order ID", "Happy to help with your return ,Please provide a valid order ID for your return request.");
            return new PipelineResult(request, null, null, askforId);
        }

        Optional<Order> orderOpt = Optional.ofNullable(orderRepository.getOrderById(request.orderId()));
        if (orderOpt.isEmpty()) {
            CustomerReplay askforId = new CustomerReplay("We couldn't find your order", "Happy to help with your return ,Please provide a valid order ID for order check.");
            return new PipelineResult(request, null, null, askforId);
        }
        ReasonCheck reasonCheck = reasonAgent.checkReason(request);
        EligibilityDecision eligibilityDecision = returnRules.checkEligibility(orderOpt.get(),reasonCheck.reasonType());
        return new PipelineResult(request, reasonCheck, eligibilityDecision, null);

    }
    
}
