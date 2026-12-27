package com.basics.springai.pipeline.pipelineDTO;

public record ReturnRequest(
    String orderId,
    String item,
    String reason
) {
    
}
