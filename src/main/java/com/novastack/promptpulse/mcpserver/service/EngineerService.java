package com.novastack.promptpulse.mcpserver.service;

import com.novastack.promptpulse.mcpserver.DTO.QuotaResponse;
import com.novastack.promptpulse.mcpserver.model.Engineer;
import com.novastack.promptpulse.mcpserver.repository.EngineerRepository;
import com.novastack.promptpulse.mcpserver.repository.UsageLogRepository;
import org.springframework.stereotype.Service;

import static java.lang.Math.max;

@Service
public class EngineerService {
    private EngineerRepository engineerRepository;
    private UsageLogRepository usageLogRepository;
    public EngineerService(EngineerRepository engineerRepository , UsageLogRepository usageLogRepository) {
        this.engineerRepository = engineerRepository;
        this.usageLogRepository = usageLogRepository;
    }

    public Engineer findByName(String name){
        return engineerRepository.getEngineerIdsByName(name);
    }

    public QuotaResponse getQuota(long id){

        Engineer engineer = engineerRepository.getOne(id);

        Long total = usageLogRepository.getTotalTokensByUserId(engineer);
        int max = engineer.getMonthly_token_limit();
        float percentage = (float)(total/max)*100;

        String status = "";
        if (percentage < 80) {
            status = "Normal";
        }
        else if (percentage < 100) {
            status = "Near Limit";
        }
        else {
            status = "Quota Reached";
        }

        return new QuotaResponse(total,max(max - total,0) , percentage ,status);
    }

}
