package com.novastack.promptpulse.dto;

import com.novastack.promptpulse.model.Usage_log;

public class UsageRequest {
    public long engineer_id;
    public long model_id;
    public int input_tokens;
    public int output_tokens;
    public String purpose;

    public UsageRequest(){}
    public UsageRequest(long engineer_id, long model_id, int input_tokens, int output_tokens, String purpose){
        this.engineer_id = engineer_id;
        this.model_id = model_id;
        this.input_tokens = input_tokens;
        this.output_tokens = output_tokens;
        this.purpose = purpose;
    }
}

