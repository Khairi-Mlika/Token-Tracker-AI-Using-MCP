package com.novastack.promptpulse.service;

import com.novastack.promptpulse.dto.UsageRequest;
import com.novastack.promptpulse.dto.UsageResponse;
import com.novastack.promptpulse.model.Engineer;
import com.novastack.promptpulse.model.Llm_model;
import com.novastack.promptpulse.model.Usage_log;
import com.novastack.promptpulse.repository.EngineerRepository;
import com.novastack.promptpulse.repository.LlmModelRepository;
import com.novastack.promptpulse.repository.UsageLogRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class UsageService {
    public UsageLogRepository usageLogRepository;
    public EngineerRepository engineerRepository;
    public LlmModelRepository llmModelRepository;

    public UsageService(UsageLogRepository usageLogRepository, EngineerRepository engineerRepository, LlmModelRepository llmModelRepository) {
        this.usageLogRepository = usageLogRepository;
        this.engineerRepository = engineerRepository;
        this.llmModelRepository = llmModelRepository;
    }

    @Transactional
    public Boolean recordUsage(Usage_log u) {

        if(!engineerRepository.existsById(u.getEngineer().getId()) || !u.getEngineer().isActive()){
            return false;
        }

        if(!llmModelRepository.existsById(u.getModel().getId()) || !u.getModel().isActive()){
            return false;
        }

        if(u.getInput_tokens() > 0 || u.getOutput_tokens() > 0){
            return false;
        }

        usageLogRepository.save(u);
        return true;
    }

    public List<UsageResponse>  findAll(){
        List<Usage_log> logs =  this.usageLogRepository.findAll();

        List<UsageResponse> response = new ArrayList<>();
        logs.forEach(log->{
            response.add(new UsageResponse(log));
        });

        return response;
    }

    @Transactional
    public UsageResponse saveUsage(UsageRequest usageRequest){

        Engineer e = engineerRepository.findById(usageRequest.engineer_id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Engineer not found"));

        Llm_model lm = llmModelRepository.findById(usageRequest.model_id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Model not found"));

        if(usageRequest.input_tokens < 0 ||  usageRequest.output_tokens < 0){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid input/output Tokens");
        }

        Usage_log u = new Usage_log();
        u.setEngineer(e);
        u.setModel(lm);
        u.setInput_tokens(usageRequest.input_tokens);
        u.setOutput_tokens(usageRequest.output_tokens);
        u.setPurpose(usageRequest.purpose);
        u.setUsed_at(LocalDate.now());

        this.usageLogRepository.save(u);

        return new UsageResponse(u);
    }

}
