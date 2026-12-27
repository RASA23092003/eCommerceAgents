package com.basics.springai.pipeline;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import org.springframework.stereotype.Component;

import com.basics.springai.Entity.Order;
import com.basics.springai.pipeline.pipelineDTO.EligibilityDecision;
import com.basics.springai.pipeline.pipelineDTO.ReasonType;
import com.basics.springai.pipeline.pipelineDTO.Resolution;

@Component
public class ReturnRules {
    private static final int RETURN_DAYS = 30;
    private static final int WARRANTY_DAYS = 365;

    public  EligibilityDecision checkEligibility(Order order,ReasonType reasonType) {
        if(order.getDeliveredOn()==null){
            return new EligibilityDecision(Resolution.NOT_ELIGIBLE, "Order not delivered yet,it cant be returned", 0.0);
        }
        long daysSinceDelivery = ChronoUnit.DAYS.between(order.getDeliveredOn(), LocalDate.now());

        if(daysSinceDelivery <=RETURN_DAYS) {
            return new EligibilityDecision(Resolution.REFUND, "Deliveried %d days ago,within the %d day return window".formatted(daysSinceDelivery, RETURN_DAYS),order.getTotalAmount());
        }

        if(reasonType==ReasonType.FAULTY && daysSinceDelivery <=WARRANTY_DAYS) {
            return new EligibilityDecision(Resolution.FREE_REPLACEMENT_OR_REPAIR, "Deliveried %d days ago,past the %d day return window,but eligible for 1 year warranty replacement or repair".formatted(daysSinceDelivery, WARRANTY_DAYS),0.0);
        }

        return new EligibilityDecision(Resolution.NOT_ELIGIBLE, "Deliveried %d days ago,past the %d day return window".formatted(daysSinceDelivery, RETURN_DAYS), 0.0);
    }
}
