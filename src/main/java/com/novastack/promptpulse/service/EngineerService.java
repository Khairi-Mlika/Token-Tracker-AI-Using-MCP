package com.novastack.promptpulse.service;

import com.novastack.promptpulse.dto.EngineerResponse;
import com.novastack.promptpulse.dto.QuotaResponse;
import com.novastack.promptpulse.model.Engineer;
import com.novastack.promptpulse.repository.EngineerRepository;
import com.novastack.promptpulse.repository.UsageLogRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.FlashMapManager;

import java.util.ArrayList;
import java.util.List;

import static java.lang.Math.max;

@Service
public class EngineerService {
    private EngineerRepository engineerRepository;
    private UsageLogRepository usageLogRepository;
    public  EngineerService(EngineerRepository engineerRepository , UsageLogRepository usageLogRepository) {
        this.engineerRepository = engineerRepository;
        this.usageLogRepository = usageLogRepository;
    }

    public List<EngineerResponse> findAll() {

        List<Engineer> engineers = engineerRepository.findAll();

        List<EngineerResponse> engineerResponses = new ArrayList<EngineerResponse>();
        engineers.forEach((engineer) -> {
            engineerResponses.add(new EngineerResponse(engineer));
        });

        return engineerResponses;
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
