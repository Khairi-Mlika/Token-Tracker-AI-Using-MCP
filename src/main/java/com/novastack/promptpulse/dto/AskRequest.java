package com.novastack.promptpulse.dto;

public class AskRequest {
    public String sessionId;
    public String message;
    public AskRequest(String sessionId, String message) {
        this.sessionId = sessionId;
        this.message = message;
    }
}
