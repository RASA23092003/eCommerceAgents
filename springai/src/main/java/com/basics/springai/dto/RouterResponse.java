package com.basics.springai.dto;

public class RouterResponse {
    private String category;
    private String reason;
    private String answer;

    public RouterResponse(String answer, String category, String reason) {
        this.answer = answer;
        this.category = category;
        this.reason = reason;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }
}
