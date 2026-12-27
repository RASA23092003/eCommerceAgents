package com.basics.springai.pipeline.pipelineDTO;

public record EligibilityDecision(
    Resolution resolution,
    String explanation,
    double refundAmount
) {
    
}
