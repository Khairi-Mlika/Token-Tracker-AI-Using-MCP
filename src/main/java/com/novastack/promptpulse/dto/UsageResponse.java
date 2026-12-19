package com.novastack.promptpulse.dto;

import com.novastack.promptpulse.model.Usage_log;

import java.time.LocalDate;

public class UsageResponse {
    public String engineer_name;

    public String model_name;

    public int token_count;

    public String purpose;

    public LocalDate used_at;

    public UsageResponse(Usage_log usage_log){
        this.engineer_name = usage_log.getEngineer().getFull_name();
        this.model_name = usage_log.getModel().getModel_name();
        this.token_count= usage_log.getInput_tokens() + usage_log.getOutput_tokens();
        this.purpose = usage_log.getPurpose();
        this.used_at = usage_log.getUsed_at();
    }

}
