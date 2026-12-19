package com.novastack.promptpulse.controller;

import com.novastack.promptpulse.dto.LlmModelResponse;
import com.novastack.promptpulse.service.LlmModelService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class LlmModelConroller {
    private LlmModelService llmModelService;
    
    public LlmModelConroller(LlmModelService llmModelService){
        this.llmModelService = llmModelService;
    }

    @GetMapping("/api/models")
    public List<LlmModelResponse> getLlmModels(){
        return this.llmModelService.findAll();
    }

}
