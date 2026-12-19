package com.novastack.promptpulse.dto;

import com.novastack.promptpulse.model.Llm_model;

public class LlmModelResponse {
    public String provider;
    public String model_name;
    public Boolean active;

    public LlmModelResponse(Llm_model model) {
        this.provider = model.getProvider();
        this.model_name = model.getModel_name();
        this.active = model.isActive();
    }

}
