package com.basics.springai.pipeline.pipelineDTO;

public record PipelineResult(
    ReturnRequest returnRequest,
    ReasonCheck reasonCheck,
    EligibilityDecision eligibilityDecision,
    CustomerReplay customerReplay
) {
    
}
