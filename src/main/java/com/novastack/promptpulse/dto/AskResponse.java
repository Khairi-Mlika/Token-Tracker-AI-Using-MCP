package com.novastack.promptpulse.dto;

public class AskResponse {
    public String user_message;
    public String response;

    public AskResponse(String user_message, String response) {
        this.user_message = user_message;
        this.response = response;
    }
}
