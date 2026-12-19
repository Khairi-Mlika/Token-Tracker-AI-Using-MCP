package com.novastack.promptpulse.service;

import com.novastack.promptpulse.model.Llm_model;
import com.novastack.promptpulse.repository.LlmModelRepository;
import com.novastack.promptpulse.dto.LlmModelResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LlmModelService {
    private LlmModelRepository llmModelRepository;

    public LlmModelService(LlmModelRepository llmModelRepository) {
        this.llmModelRepository = llmModelRepository;
    }

    public List<LlmModelResponse> findAll() {
        List<Llm_model>  llmModels = llmModelRepository.findAll();
        List<LlmModelResponse> modelResponses = new ArrayList<>();
        llmModels.forEach(llmModel -> {
           modelResponses.add(new LlmModelResponse(llmModel));
        });
        return modelResponses;
    }
}
