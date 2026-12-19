package com.novastack.promptpulse.mcpserver.DTO;

public class QuotaResponse {
    public Long consumed_tokens;
    public Long remaining_tokens;
    public float percentage;
    public String status;

    public QuotaResponse(Long consumed_tokens, Long remaining_tokens, float percentage, String status) {
        this.consumed_tokens = consumed_tokens;
        this.remaining_tokens = remaining_tokens;
        this.percentage = percentage;
        this.status = status;
    }

}
